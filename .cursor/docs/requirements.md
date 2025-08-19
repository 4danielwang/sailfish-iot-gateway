# 需求汇总-

1、创建一个 netty 服务器，实现 boss group 和 worker group。
2、netty pipeline 要负责实现拆包粘包、云快充协议的编码解码、心跳检测、指令处理、最大设备数量限制
3、指令处理不能阻塞 worker group，使用独立的线程池实现业务处理
4、云快充协议的指令非常多（几十个），每个指令的帧类型、消息体内容、消息体长度都不一样。指令分为上行和下行
5、实现会话管理，处理设备登录、设备离线。保证会话的幂等性
6、需要保证序列号的管理得当，当请求有响应序列号相同，否则递增。设备离线或者递增到溢出，序列号归 0
7、编码解码器需要把原始的设备消息（二进制）转换为网关内部的模型（dto），网关内的业务处理器负责把内部模型（dto）转为业务系统需要的格式（json，protobuf 等）用于 dubbo/kafka 交互，这是一个三层的转换模型
8、消息处理需要支持上行消息、上行回复消息、下行消息。上行消息处理，就是从设备采集的，最终需要转换成 kafka 消息的业务功能。
9、上行消息部分根据指令表的要求，可能需要发送一个异步的上行消息响应消息，这个消息是从 kafka 消息转换成二进制消息发给设备的
10、指令处理器需要根据详细指令表（略），处理所有的上行、下行、上行回复的消息。
11、所有网关实例的上行消息通过一个 UPSTREAM_DATA_TOPIC 发送给 kafka。根据上行消息是否需要异步上行回复消息，发送的消息需要附带上 reply_to 字段，他的值就是回复消息需要发送的 topic。业务系统根据 reply_to 实现异步的请求-响应模式，精确的回程路由。
12、指令中要求实时性的指令使用 RPC（request-response）调用。对于数据上报类的指令，使用 MQ（fire and forget）。
13、下行消息通过 dubbo 接口，直接从发给设备。需要 CompletableFuture 异步非阻塞的发送到设备，保证指令下发接口的吞吐量
14、合理的设计类的职责，利用设计模式，做到职责分离，代码结构清晰

## 一、搭建项目结构，项目初始化

com.yuncharge.gateway

- bootstrap
- config
- protocol
  - handler
  - codec
  - dto
- biz
  - impl
- session
- adapter
  - in
    - dubbo
    - kafka
  - out
    - kafka
- common

项目初始化暂未完成，需要进行如下的调整，我将描述云快充 1.5 协议，也就是我正在开发的这个协议，根据我的协议，来调整 common 包下面没有用的东西。
此外我会给你一些额外的类，请你复用他。

### 云快充 1.5 应用协议格式

|起始标志 |数据长度 |序列号 |加密标志 | 帧类型 |消息体 |校验码 |
|1B |1B | 2B | 1B| 1B | NB| 2B|

- 起始标志固定 0x68
- 数据长度不超过 200B。
- 序列号从 0 开始，不断增加，溢出后归 0
- 加密标志固定 0x00
- 帧类型就是指令的类型码
- 校验码，根据给的校验算法计算

#### 字段格式

- 各字段用到的格式可能是不同的，包括二进制、BCD、ASCII
- 对于小数，根据指令要求，去掉小数保存
- 时间使用 CP56Time2a 格式

### 实现辅助工具类 CrcUtil 和 BCDUtil 和 ByteUtil

### 附录 11.1 充电停止原因代码表

#### 充电完成

0x40~0x49

#### 充电启动失败

0x4A~0x69

#### 充电异常停止

0x6A~0x8F

#### 未知原因停止

0x90

### 时间格式 CP56Time2a

按照如下的参考代码来编码解码时间格式的字段

```
package sanbing.jcpp.infrastructure.util.codec;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;

import java.time.LocalDateTime;

public class CP56Time2aUtil {

    // 常量定义，用于字段完整性校验
    private static final int MAX_MILLIS = 59999; // 毫秒最大值 (60 * 1000 - 1)
    private static final int MAX_MINUTE = 59; // 分钟最大值
    private static final int MAX_HOUR = 23; // 小时最大值
    private static final int MIN_DAY = 1; // 天最小值
    private static final int MAX_MONTH = 12; // 月份最大值
    private static final int MAX_YEAR = 99; // 年份最大值（两位数年份）

    /**
     * 编码 LocalDateTime 为 CP56Time2a 格式（使用 Netty 的 ByteBuf，小端字节序）
     *
     * @param dateTime 要编码的 LocalDateTime 对象
     * @return 编码后的字节数组
     */
    public static byte[] encode(LocalDateTime dateTime) {
        ByteBuf buffer = Unpooled.buffer(7); // 创建一个 7 字节的缓冲区

        // 编码毫秒部分（16 位无符号整数，存储为小端字节序）
        int millis = (dateTime.getSecond() * 1000) + (dateTime.getNano() / 1_000_000);
        buffer.writeByte(millis & 0xFF);       // 写入低字节
        buffer.writeByte((millis >> 8) & 0xFF); // 写入高字节

        // 编码分钟（6 位有效 + 1 位有效性位 IV，假设 IV 为 0 表示时间有效）
        byte minute = (byte) (dateTime.getMinute() & 0x3F); // 仅保留 6 位
        buffer.writeByte(minute);

        // 编码小时（5 位有效）
        byte hour = (byte) (dateTime.getHour() & 0x1F); // 仅保留 5 位
        buffer.writeByte(hour);

        // 编码天（5 位有效）
        byte day = (byte) (dateTime.getDayOfMonth() & 0x1F); // 仅保留 5 位
        buffer.writeByte(day);

        // 编码月份（4 位有效）
        byte month = (byte) (dateTime.getMonthValue() & 0x0F); // 仅保留 4 位
        buffer.writeByte(month);

        // 编码年份（7 位有效，两位数年份）
        byte year = (byte) (dateTime.getYear() % 100); // 取年份后两位
        buffer.writeByte(year);

        // 返回字节数组
        byte[] result = new byte[7];
        buffer.readBytes(result);
        return result;
    }

    /**
     * 解码 CP56Time2a 格式字节数组为 LocalDateTime 对象（使用 Netty 的 ByteBuf，小端字节序）
     *
     * @param data 字节数组，长度必须为 7
     * @return 解码后的 LocalDateTime 对象
     * @throws IllegalArgumentException 如果字段值超出范围或数组长度不合法
     */
    public static LocalDateTime decode(byte[] data) {
        // 校验输入字节数组长度
        if (data == null || data.length != 7) {
            throw new IllegalArgumentException("CP56Time2a 数据长度必须为 7 字节");
        }

        ByteBuf buffer = Unpooled.wrappedBuffer(data); // 创建 ByteBuf 包装输入数据

        // 解码毫秒部分（16 位无符号整数，小端字节序）
        int millis = (buffer.readUnsignedByte()) | (buffer.readUnsignedByte() << 8);
        if (millis > MAX_MILLIS) {
            throw new IllegalArgumentException("毫秒值超出范围: " + millis);
        }
        int seconds = millis / 1000; // 秒
        int nanos = (millis % 1000) * 1_000_000; // 纳秒

        // 解码分钟（校验 6 位有效值）
        int minute = buffer.readUnsignedByte() & 0x3F;
        if (minute > MAX_MINUTE) {
            throw new IllegalArgumentException("分钟值超出范围: " + minute);
        }

        // 解码小时（校验 5 位有效值）
        int hour = buffer.readUnsignedByte() & 0x1F;
        if (hour > MAX_HOUR) {
            throw new IllegalArgumentException("小时值超出范围: " + hour);
        }

        // 解码天（校验 5 位有效值）
        int day = buffer.readUnsignedByte() & 0x1F;
        if (day < MIN_DAY) {
            throw new IllegalArgumentException("天值超出范围: " + day);
        }

        // 解码月份（校验 4 位有效值）
        int month = buffer.readUnsignedByte() & 0x0F;
        if (month < 1 || month > MAX_MONTH) {
            throw new IllegalArgumentException("月份值超出范围: " + month);
        }

        // 解码年份（校验 7 位有效值）
        int year = 2000 + (buffer.readUnsignedByte() & 0x7F); // 假设年份基于 2000 年
        if ((year - 2000) > MAX_YEAR) {
            throw new IllegalArgumentException("年份值超出范围: " + year);
        }

        // 构造 LocalDateTime 对象
        return LocalDateTime.of(year, month, day, hour, minute, seconds, nanos);
    }
}
```

### 指令消息体详细内容

这里给出几个关键的指令，实现这些指令即可

#### 指令目录

- 0x01 登录认证
- 0x02 登录认证应答
- 0x03 心跳包
- 0x04 心跳应答
- 0x05 计费模型验证请求
- 0x06 计费模型验证请求应答
- 0x09 计费模型请求
- 0x0A 计费模型请求应答
- 0x13 离线监测数据上报
- 0x33 远程开机命令回复
- 0x34 远程开机命令
- 0x35 远程停机命令回复
- 0x36 远程停机命令
- 0x3B 交易记录
- 0x40 交易记录确认
- 0x55 对时设置应答
- 0x56 对时设置
- 0x57 计费模型设置应答
- 0x58 计费模型设置
- 0x91 远程重启应答
- 0x92 远程重启
- 0x93 远程更新应答
- 0x94 远程更新

下面是所有消息类型的消息体正文字段详细描述，按照 |字段序号 | 参数名称 | 字段长度 ｜ 备注 | 的格式来描述每一个消息体字段

#### 0x01 充电桩登录认证

1 桩编码 BCD 码 7 不足 7 位补 0
2 桩类型 BIN 码 1 0 表示直流桩，1 表示交流桩
3 充电枪数量 BIN 码 1
4 通信协议版本 BIN 码 1 版本号乘 10，v1.0 表示 0x0A
5 程序版本 ASCII 码 8 不足 8 位补零
6 网络链接类型 BIN 码 1 0x00 SIM 卡 0x01 LAN0 x02 WAN 0x03 其他
7 Sim 卡 BCD 码 10 不足 10 位补零，取不到置零
8 运营商 BIN 码 1 0x00 移动 0x02 电信 0x03 联通 0x04 其他

#### 0x02 登录认证应答

1 桩编码 BCD 码 7 不足 7 位补 0
2 登陆结果 BIN 码 1 0x00：登陆成功 0x01:登陆失败

#### 0x03 心跳包

1 桩编码 BCD 码 7 不足 7 位补 0
2 枪号 BCD 码 1
3 枪状态 BIN 码 1 0x00：正常 0x01：故障

#### 0x04 心跳应答

1 桩编码 BCD 码 7 不足 7 位补 0
2 枪号 BCD 码 1
3 心跳应答 BIN 码 1 置 0

#### 0x05 计费模型验证请求

1 桩编号 BCD 码 7 不足 7 位补 0
2 计费模型编号 BCD 码 2 首次连接到平台时置零

#### 0x06 计费模型验证请求应答

1 桩编号 BCD 码 7 不足 7 位补 0
2 计费模型编号 BCD 码 2
3 验证结果 BIN 码 1 0x00 桩计费模型与平台一致 0x01 桩计费模型与平台不一致

#### 0x09 计费模型请求

1 桩编号 BCD 码 7 不足 7 位补 0

#### 0x0A 计费模型请求应答

1 桩编号 2 计费模型编号 3 尖费电费费率 4 尖服务费费率 5 峰电费费率 序号 谷服务费费率 计损比例 数据类型 长度(Byte) 备注
BCD 码 7 不足 7 位补 0
BCD 码 2 固定值：01 00
BIN 码 4 精确到五位小数
BIN 码 4 精确到五位小数
BIN 码 4 精确到五位小数
6 峰服务费费率 BIN 码 4 精确到五位小数
7 平电费费率 BIN 码 4 精确到五位小数
8 平服务费费率 BIN 码 4 精确到五位小数
9 谷电费费率 BIN 码 4 精确到五位小数
10 BIN 码 4 精确到五位小数
11 BIN 码 1 见名词解释
12 0：00 ～ 0：30 时段费率号 BIN 码 1 0x00：尖费率 0x01：峰费率 0x02：
平费率 0x03：谷费率
13 0：30 ～ 1：00 时段费率号 BIN 码 1 同上
…… …… …… …… ……
58 23：00 ～ 23：30 时段费率号 BIN 码 1 同上
59 23：30 ～ 0：00 时段费率号 BIN 码 1 同上

#### 0x13 离线监测数据上报

1 交易流水号 BCD 码 16 见名词解释
2 桩编号 BCD 码 7 不足 7 位补 0
3 枪号 BCD 码 1
4 状态 BIN 码 1 0x00：离线 0x01：故障 0x02：空闲 0x03：充电 需做到变位上送
5 枪是否归位 BIN 码 1 0x00 否 0x01 是 0x02 未知（无法检测到枪是否插回枪座即未知）
6 是否插枪 BIN 码 1 0x00 否 0x01 是需做到变位上送
7 输出电压 BIN 码 2 精确到小数点后一位；待机置零
8 输出电流 BIN 码 2 精确到小数点后一位；待机置零
9 枪线温度 BIN 码 1 整形，偏移量-50；待机置零
10 枪线编码 BIN 码 8 没有置零
11 SOC BIN 码 1 待机置零；交流桩置零
12 电池组最高温度 BIN 码 1 整形，偏移量-50 ºC；待机置零；交流桩置零
13 累计充电时间 BIN 码 2 单位：min；待机置零
14 剩余时间 BIN 码 2 单位：min；待机置零、交流桩置零
15 充电度数 BIN 码 4 精确到小数点后四位；待机置零
16 计损充电度数 BIN 码 4 精确到小数点后四位；待机置零未设置计损比例时等于充电度数
17 已充金额 BIN 码 4 精确到小数点后四位；待机置零（电费+服务费）\*计损充电度数
18 硬件故障 BIN 码 2 Bit 位表示（0 否 1 是），低位到高位顺序 Bit1：急停按钮动作故障；Bit2：无可用整流模块；Bit3：出风口温度过高；Bit4：交流防雷故障；Bit5：交直流模块 DC20 通信中断；Bit6：绝缘检测模块 FC08 通信中断；Bit7：电度表通信中断；Bit8：读卡器通信中断；Bit9：RC10 通信中断；Bit10：风扇调速板故障；Bit11：直流熔断器故障；Bit12：高压接触器故障；Bit13：门打开；

#### 0x33 远程开机命令回复

1 交易流水号 BCD 码 16
2 桩编号 BCD 码 7 不足 7 位补 0
3 枪号 BCD 码 1
4 启动结果 BCD 码 1 0x00 失败 0x01 成功
5 失败原因 BIN 码 1 0x00 无 0x01 设备编号不匹配 0x02 枪已在充电 0x03 设备故障 0x04 设备离线 0x05 未插枪桩在收到启充命令后,检测到未插枪则发送 0x33 报文回复充电失败。若在 60 秒（以收到 0x34 时间开始计算）内检测到枪重新连接，则补送 0x33 成功报文;超时或者离线等其他异常，桩不启
充、不补发 0x33 报文

#### 0x34 远程开机命令

1 交易流水号 BCD 码 16 见名词解释
2 桩编号 BCD 码 7 不足 7 位补 0
3 枪号 BCD 码 1
4 逻辑卡号 BCD 码 8 显示在屏幕上，不足补零,逻辑卡号为卡面印刷卡号
5 物理卡号 BIN 码 8 不足补零，桩与平台交互需使用的物理卡号
6 账户余额 BIN 码 4 保留到小数点两位

#### 0x35 远程停机命令回复

1 桩编号 BCD 码 7 不足 7 位补 0
2 枪号 BCD 码 1
3 停止结果 BCD 码 1 0x00 失败 0x01 成功
4 失败原因 BIN 码 1 0x00 无 0x01 设备编号不匹配 0x02 枪未处于充电状态 0x03 其他

#### 0x36 远程停机命令

1 桩编号 BCD 码 7 不足 7 位补 0
2 枪号 BCD 码 1

#### 0x3B 交易记录

1 交易流水号 BCD 码 16 见名词解释
2 桩编号 BCD 码 7 不足 7 位补 0
3 枪号 BCD 码 1
4 开始时间 BIN 7 CP56Time2a 格式
5 结束时间 BIN 7 CP56Time2a 格式
6 尖单价 BIN 4 精确到小数点后四位
7 尖电量 BIN 4 精确到小数点后四位
8 计损尖电量 BIN 4 精确到小数点后四位
9 尖金额 BIN 4 精确到小数点后四位
10 峰单价 BIN 4 精确到小数点后五位（峰电费+峰服务费）
11 峰电量 BIN 4 精确到小数点后四位
12 计损峰电量 BIN 4 精确到小数点后四位
13 峰金额 BIN 4 精确到小数点后四位
14 平单价 BIN 4 精确到小数点后五位（峰电费+峰服务费）
15 平电量 BIN 4 精确到小数点后四位
16 计损平电量 BIN 4 精确到小数点后四位
17 平金额 BIN 4 精确到小数点后四位
18 谷单价 BIN 4 精确到小数点后四位
19 谷电量 BIN 4 精确到小数点后四位
20 计损谷电量 BIN 4 精确到小数点后四位
21 谷金额 BIN 4 精确到小数点后四位
22 电表总起值 BIN 4 精确到小数点后四位
23 电表总止值 BIN 4 精确到小数点后四位
24 总电量 BIN 4 精确到小数点后四位
25 计损总电量 BIN 4 精确到小数点后四位
26 消费金额 BIN 4 精确到小数点后四位，包含电费、服务费
27 电动汽车唯一标识 ASCII 17 VIN 码，此处 VIN 码和充电时 VIN 码不同，正序直接上传，无需补 0 和反序
28 交易标识 BIN 1 0x01：app 启动 0x02：卡启动 0x04：离线卡启动 0x05: vin 码启动充电
29 交易日期、时间 BIN 7 CP56Time2a 格式
30 停止原因 BIN 1 见附录 11.1
31 物理卡号 BIN 码 8 不足 8 位补 0

#### 0x40 交易记录确认

1 交易流水号 BCD 码 16
2 确认结果 BIN 码 1 0x00 上传成功 0x01 非法账单

#### 0x55 对时设置应答

1 桩编号 BCD 码 7
2 当前时间 BIN 码 7 CP56Time2a 格式

#### 0x56 对时设置

1 桩编号 BCD 码 7
2 当前时间 BIN 码 7 CP56Time2a 格式

#### 0x57 计费模型设置应答

1 桩编号 BCD 码 7
2 BIN 码 1 设置结果 0x00 失败 0x01 成功

#### 0x58 计费模型设置

1 桩编号 BCD 码 7 不足 7 位补 0
2 计费模型编码 BCD 码 2
3 尖费电费费率 BIN 码 4 精确到五位小数
4 尖服务费费率 BIN 码 4 精确到五位小数
5 峰电费费率 BIN 码 4 精确到五位小数
6 峰服务费费率 BIN 码 4 精确到五位小数
7 平电费费率 BIN 码 4 精确到五位小数
8 平服务费费率 BIN 码 4 精确到五位小数
9 谷电费费率 BIN 码 4 精确到五位小数
10 BIN 码 4 精确到五位小数
11 BIN 码 1 见名词解释
12 0：00 ～ 0：30 时段费率号 BIN 码 1 0：尖费率 1：峰费率 2：平费率 3：谷费率
13 0：30 ～ 1：00 时段费率号 BIN 码 1 同上
…… …… …… …… ……
58 23：00 ～ 23：30 时段费率号 BIN 码 1 同上
59 23：30 ～ 0：00 时段费率号 BIN 码 1 同上

#### 0x91 远程重启应答

1 桩编号 BCD 码 7
2 设置结果 BIN 码 1 0x00 失败 0x01 成功

#### 0x92 远程重启

1 桩编号 BCD 码 7
2 执行控制 BIN 码 1 0x01：立即执行 0x02：空闲执行

#### 0x93 远程更新应答

1 桩编号 BCD 码 7
2 升级状态 BIN 码 1 0x00-成功 0x01-编号错误 0x02-程序与桩型号不符 0x03-下载更新文件超时

#### 0x94 远程更新

1 桩编号 BCD 码 7
2 桩型号 BIN 码 1 0x01：直流 0x02：交流
3 桩功率 BIN 码 2 不足 2 位补零
4 升级服务器地址 ASCII 码 16 不足 16 位补零
5 升级服务器端口 BIN 码 2 不足 2 位补零
6 用户名 ASCII 码 16 不足 16 位补零
7 密码 ASCII 码 16 不足 16 位补零
8 文件路径 ASCII 码 32 不足 32 位补零，文件路径名由平台定义
9 执行控制 BIN 码 1 0x01：立即执行 0x02：空闲执行
10 下载超时时间 BIN 码 1 单位：min

## 设备交互流程

这里用 plantuml 描述交互

### 上电流程

@startuml
充电桩 -> 网关服务器: 1<0x01 登录认证>
网关服务器 -> 网关服务器: 电桩信息业务校验
网关服务器 -> 充电桩: 2<0x02 登录认证应答>
充电桩 -> 网关服务器: 3<0x05 计费模型验证请求>
网关服务器 -> 网关服务器: 计费模型业务校验
网关服务器 -> 充电桩: 4<0x06 计费模型验证请求应答>
充电桩 -> 网关服务器: 5<0x13 补送离线存储数据>
充电桩 -> 网关服务器: 6<0x09 计费模型请求（如果计费模型不一致）>
网关服务器 -> 充电桩: 7<0x0A 计费模型请求应答>
充电桩 -> 网关服务器: 8<0x03 充电桩心跳包>
网关服务器 -> 充电桩: 9<0x04 心跳包应答>
@enduml

### 充电流程

@startuml
充电桩 <- 网关服务器: 1<0x34 远程控制启机>
充电桩 <- 充电桩: 硬件开启充电
充电桩 -> 网关服务器: 2<0x33 远程启机命令回复>
充电桩 -> 网关服务器: 3<0x11,0x15~0x25 上传监测数据>
网关服务器 -> 充电桩: 4<0x36 远程停机>
充电桩 <- 充电桩: 硬件结束充电
充电桩 -> 网关服务器: 5<0x39 交易记录>
网关服务器-> 网关服务器: 业务系统结算扣费
网关服务器 -> 充电桩: 6<0x40 交易记录回复>
@enduml

## 指令实现

指令类型：

- 请求响应模式
- 异步 MQ（fire and forget）模式
- 异步 RPC（CompletableFuture）模式
