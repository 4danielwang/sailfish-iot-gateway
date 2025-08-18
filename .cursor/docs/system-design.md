# sailfish-iot-gateway-server 详细设计

这部分包括整体代码结构和具体的类的职责功能描述

com.yuncharge.gateway

- bootstrap
  - GatewayServer
  - ServerChannelInitializer
- config
  - GatewayProperties
- protocol
  - handler
    - IdleStateHandler
    - IdleEventHandler
    - MaxConnectionLimitHandlere
    - YunChargeFrameDecoder
    - YunChargeMessageCodec
    - BizHandler
  - codec
    - IMessageBodyCodec<T>
    - MessageBodyCodecFactory
    - impl
  - dto
    - request
    - response
    - YunChargeMessage<T>
- biz
  - ICommandHandler
  - CommandHandlerFactory
  - impl
- session
  - Session
  - SessionManager
- adapter
  - in
    - dubbo
    - kafka
  - out
    - kafka
- common

2、boostrap 包
该包负责 netty 服务器的启动与引导

1、GatewayServer
● 负责初始化并启动 Netty 服务器
● 通过 CommandLineRunner，保证在启动的时候不阻塞 Springboot 的 main 线程
● 创建 bossGroup,workerGroup,绑定端口，优雅关闭资源
2、ServerChannelInitializer
● 负责创建 ChannelPipeline 结构
● 按顺序添加 Handler
○ 最大连接数量限制 MaxConnectionLimitHandler
○ 心跳检测 IdleStateHandler
○ 处理 IdleState：IdleEventHandler
○ 拆包粘包 YunChargeFrameDecoder
○ 协议编码解码器 YunChargeMessageCodec
○ 指令分发 BizHandler
3、protocol 包
该包负责协议处理
3.1 handler 包
● MaxConnectionLimitHandler: 根据配置，限制单机最大连接数
● YunChargeFrameDecoder: 根据协议格式，继承 LengthFieldBasedFrameDecoder,实现拆包粘包
● YunChargeMessageCodec: 负责把二进制的 BytBuf 转换成网关内部 YunChargeMessage 模型
○ 继承 ByteToMessageCodec 实现
○ decode
■ 接受 ByteBuf
■ 按顺序解析协议头（header 各字段）、header 格式校验，起始位，CRC
■ 根据 frameType，借助 MessageBodyCodecFactory,获取 IMessageBodyCodec 接口，把消息体 decode 成 Request DTO 对象
■ 组装完整的 YunChargeMessage<T>对象向后传递
○ encode
■ 接受一个 YunChargeMessage<T>
■ 根据 frametype，借助 MessageBodyCodecFactory,获取 IMessageBodyCodec 接口,把 YunChargeMessage encode 成 ByteBuf
■ 组装协议头，计算指定字段的 CRC
■ 输出完整的 ByteBuf
3.1 codec 包
负责云快充协议消息体的编码解码
● IMessageBodyCodec<T> // 消息体编码、解码接口
○ T decode(ByteBuf bodyBuffer) //解码
○ ByteBuf encode(T dto) // 编码
● MessageBodyCodecFactory
○ 编码器的工厂，注册中心，维护 frameType 到 IMessageBodyCodec 的实现的映射
○ getCodec(byte frameType): 根据 frameType 查编码解码器
● impl // 所有的消息体编码解码实现类
○ Demo01RequestCodec
○ Demo02ResponseCodec
○ ...
3.2 dto 包
网关内部的所有消息模型

● YunChargeMessage<T> 协议帧统一消息模型
○ 云快充 header 部分的公共字段：序列号、帧类型等头部字段
○ T body：具体的消息体类型
● request // 包
○ 存云快充协议下规定的所有上行消息体对象
● response // 包
○ 存云快充协议下规定的所有下行消息体对象

4、session 包
设备（客户端）的会话管理，只需要考虑直连设备的会话管理，不需要考虑一带多的情况
● Session
○ 封装客户端连接的所有状态信息
○ 核心属性
■ String deviceId 设备号
■ Channel channel 连接通道
■ AtomicInteger sequenceNumber 会话序列号
■ lastHeartbeatTime 最近心跳时间
■ isAuthenticated 是否登录
○ getNextSequence() 获取下一个序列号
● SessionManager
○ 会话管理器，全局单例对象
○ 核心属性
■ map deviceIdToSessionMap 通过设备 id 找会话
■ map channelIdToSessionMap 通过 channelId 找会话
○ login(Channel, deviceId)：设备登录，需要处理幂等性
■ 已经存在 session，关闭旧的 channel，删除旧 session，创建新 session
○ logout（Channel）设备离线 退出登录，清理 session
○ getSessionByDeviceId(String deviceId)

5、biz 包
指令的业务处理
● ICommandHandler 命令处理接口
○ void handle(Session session, YunChargeMessage<T> message)
● CommandHandlerFactory 命令处理器工厂，注册中心
○ map handlerMap
○ getHandler(byte frameType)
○ 自定义一个注解，在启动的时候自动扫描并注册到工厂的 map
● impl // 具体的 command 实现
○ Demo01RequestHandler // demo01 请求指令业务处理哦
○ ...
6、configuration 包
配置类的管理
● GatewayProperties 网关的配置属性
7、common 包

8、adapter 包
适配器层（端口适配器模式），与外部系统进行交互

8.1 in 包
入站适配器
● dubbo 包： 实现 api 模块定义的 DubboService
○ 主要是提供指令下发的接口
● kafka 包：监听外部 kafka 消息
8.2 out 包
出站适配器
● kafka 包：发送 kafka 消息
○ KafkaProducerService

## channelpipeline 参考

这是之前我自己写的 pipeline 结构

```
        return switch (type){
            case BINARY -> new ChannelInitializer<>() {
                @Override
                protected void initChannel(SocketChannel ch) throws Exception {
                    ch.pipeline()
                            .addLast(new ConnectionLimitHandler(protocolName, 10000)) // 限制最大连接数
                            .addLast(new IdleStateHandler(IDLE_READ_TIMEOUT_ONE_HOUR_SECONDS, 0, 0, TimeUnit.SECONDS)) // 空闲检测
                            .addLast(new IdleEventHandler()) // 空闲检测
                            .addLast(new LengthFieldBasedFrameDecoder(256, 1, 1, 2, 0)) // 拆包粘包
                            .addLast(new DownlinkMessageEncoder(protocolName, processor))// 编码器
                            .addLast(new ProtocolDecoder<>(protocolName, ProtocolDecoder::toByteArray)) // 解码器
                            .addLast(new UplinkMessageDecoder<>(protocolName, processor)); // 解码器
                }
            };
            case null, default -> throw new IllegalArgumentException("Unsupported PacketType :" + type);
        };

    }
```
