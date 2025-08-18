# Sailfish IoT Gateway Server 开发任务清单

## 第一阶段开发任务

### 🏗️ 基础架构搭建

#### 1. 项目结构初始化

- [ ] 创建完整的包目录结构
  ```
  com.sailfish.gateway
    ├── bootstrap/
    ├── config/
    ├── protocol/
    │   ├── handler/
    │   ├── codec/
    │   └── dto/
    ├── biz/
    ├── session/
    ├── adapter/
    │   ├── in/
    │   └── out/
    └── common/
  ```

#### 2. Maven 依赖配置

- [ ] 配置 Netty 依赖 (io.netty:netty-all)
- [ ] 配置 Spring Boot Starter 依赖
- [ ] 配置 Kafka 依赖 (spring-kafka)
- [ ] 配置 Dubbo 依赖 (apache-dubbo-spring-boot-starter)
- [ ] 配置日志依赖 (logback, slf4j)=
- [ ] 配置测试依赖 (spring-boot-starter-test, junit5)

### ⚙️ 核心配置

#### 3. 网关配置管理

- [ ] 实现 `GatewayProperties` 配置类
  - 端口配置
  - 最大连接数配置
  - 心跳超时配置
  - 线程池配置
- [ ] 创建 `application.yml` 配置文件
- [ ] 实现配置验证和默认值

### 📡 协议层实现

#### 4. 数据传输对象(DTO)

- [ ] 实现 `YunChargeMessage<T>` 统一消息模型
  - header 字段：序列号、帧类型、设备 ID、时间戳等
  - body 泛型：具体消息体类型
- [ ] 创建 `request` 包及上行消息 DTO
- [ ] 创建 `response` 包及下行消息 DTO

#### 5. 消息编码解码框架

- [ ] 实现 `IMessageBodyCodec<T>` 接口
  - `T decode(ByteBuf bodyBuffer)` 方法
  - `ByteBuf encode(T dto)` 方法
- [ ] 实现 `MessageBodyCodecFactory` 工厂类
  - 维护 frameType 到编码器的映射
  - 提供 `getCodec(byte frameType)` 方法
  - 支持自动注册机制

#### 6. 协议处理器链

- [ ] 实现 `YunChargeFrameDecoder`
  - 继承 `LengthFieldBasedFrameDecoder`
  - 处理拆包粘包问题
  - 协议格式校验
- [ ] 实现 `YunChargeMessageCodec`
  - 继承 `ByteToMessageCodec`
  - 解析协议头部字段
  - CRC 校验
  - 委托消息体编码解码

### 🔗 连接管理

#### 7. 会话管理系统

- [ ] 实现 `Session` 会话对象
  - 设备 ID、Channel、序列号管理
  - 心跳时间、认证状态
  - `getNextSequence()` 序列号生成
- [ ] 实现 `SessionManager` 会话管理器
  - 设备 ID 和 Channel 的双向映射
  - `login(Channel, deviceId)` 幂等登录
  - `logout(Channel)` 退出登录
  - 会话查询方法

#### 8. 连接控制处理器

- [ ] 实现 `MaxConnectionLimitHandler`
  - 基于配置的连接数限制
  - 超限时的拒绝策略
- [ ] 实现心跳检测机制
  - 复用 Netty 的 `IdleStateHandler`
  - 实现 `IdleEventHandler` 处理空闲事件
  - 心跳超时的连接清理

### 🎯 业务处理层

#### 9. 命令处理框架

- [ ] 实现 `ICommandHandler` 接口
  - `void handle(Session session, YunChargeMessage<T> message)` 方法
- [ ] 实现 `CommandHandlerFactory` 工厂
  - 维护 frameType 到处理器的映射
  - 支持注解自动扫描注册
  - 提供 `getHandler(byte frameType)` 方法

#### 10. 业务处理器

- [ ] 实现 `BizHandler` 主业务处理器
  - 独立线程池执行业务逻辑
  - 避免阻塞 Netty Worker 线程
  - 异常处理和日志记录

### 🚀 服务器启动

#### 11. Netty 服务器

- [ ] 实现 `ServerChannelInitializer` 管道初始化
  - 按顺序添加 Handler 链
  - 配置 Channel 参数
- [ ] 实现 `GatewayServer` 服务器启动类
  - 实现 `CommandLineRunner` 接口
  - 创建 BossGroup 和 WorkerGroup
  - 端口绑定和优雅关闭

### 🔄 外部系统适配

#### 12. 消息队列集成

- [ ] 实现 Kafka 出站适配器
  - `KafkaProducerService` 消息发送
  - 上行消息发送到 `UPSTREAM_DATA_TOPIC`
  - reply_to 字段管理
- [ ] 实现 Kafka 入站适配器
  - 异步回复消息监听
  - 消息格式转换

#### 13. RPC 服务集成

- [ ] 实现 Dubbo 入站适配器
  - 下行指令接口实现
  - `CompletableFuture` 异步处理
  - 错误处理和超时管理

### 🛠️ 高级特性

#### 14. 序列号管理

- [ ] 实现请求-响应序列号匹配
- [ ] 处理序列号溢出重置
- [ ] 设备离线时序列号清理

#### 15. 消息路由策略

- [ ] 实现 RPC vs MQ 路由决策
  - 实时性指令 → RPC 调用
  - 数据上报类 → MQ 发送
- [ ] 实现异步回复机制
  - reply_to 字段处理
  - 精确回程路由

#### 16. 异步处理优化

- [ ] 下行消息 CompletableFuture 处理
- [ ] 线程池配置优化
- [ ] 背压和流控机制

### 🧪 示例实现

#### 17. 示例编码解码器

- [ ] 实现 `Demo01RequestCodec`
- [ ] 实现 `Demo02ResponseCodec`
- [ ] 编写编码解码单元测试

#### 18. 示例命令处理器

- [ ] 实现 `Demo01RequestHandler`
- [ ] 实现设备登录处理器
- [ ] 实现心跳处理器

### 🔧 质量保证

#### 19. 异常处理

- [ ] 全局异常处理机制
- [ ] 协议错误处理
- [ ] 网络异常恢复

#### 20. 日志和监控

- [ ] 结构化日志输出
- [ ] 性能指标收集
- [ ] 连接状态监控

#### 21. 测试覆盖

- [ ] 核心组件单元测试
- [ ] 协议编码解码测试
- [ ] 会话管理集成测试
- [ ] 端到端功能测试

### 📚 文档和部署

#### 22. 文档编写

- [ ] API 接口文档
- [ ] 协议设计文档
- [ ] 部署运维文档

## 开发优先级

### P0 (核心功能)

1. 项目结构和依赖配置
2. 协议 DTO 和编码解码框架
3. Netty 服务器和管道配置
4. 会话管理系统
5. 基础命令处理框架

### P1 (关键功能)

6. 外部系统适配器
7. 序列号和路由管理
8. 异步处理机制
9. 示例实现

### P2 (增强功能)

10. 高级特性优化
11. 质量保证
12. 文档和测试

## 注意事项

1. **设计模式应用**：

   - 工厂模式：编码器和处理器工厂
   - 策略模式：路由策略选择
   - 观察者模式：会话状态变化
   - 适配器模式：外部系统集成

2. **性能考虑**：

   - 避免阻塞 Netty 线程
   - 合理的线程池配置
   - 内存管理和对象复用
   - 异步非阻塞设计

3. **可扩展性**：

   - 插件化的编码器注册
   - 灵活的消息路由配置
   - 模块化的处理器实现

4. **可靠性**：
   - 完善的异常处理
   - 会话状态一致性
   - 消息传递可靠性
   - 优雅的服务关闭
