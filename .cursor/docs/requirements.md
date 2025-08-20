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
