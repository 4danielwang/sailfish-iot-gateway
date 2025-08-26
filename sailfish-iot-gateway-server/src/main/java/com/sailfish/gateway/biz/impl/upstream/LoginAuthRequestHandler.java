package com.sailfish.gateway.biz.impl.upstream;

import com.sailfish.gateway.adapter.out.kafka.KafkaProducerService;
import com.sailfish.gateway.adapter.out.kafka.mapper.LoginAuthRequestMapper;
import com.sailfish.gateway.biz.IUpstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.config.GatewayProperties;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.protocol.dto.upstream.LoginAuthRequest;
import com.sailfish.gateway.session.Session;
import com.sailfish.gateway.session.SessionManager;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;


/**
 * 登录认证请求处理器
 *
 * @author sailfish
 * @date 2024/7/26
 */
@Slf4j
@Component
@CommandHandler(frameType = 0x01)
public class LoginAuthRequestHandler implements IUpstreamCommandHandler<LoginAuthRequest> {

    private final SessionManager sessionManager;
    private final KafkaProducerService kafkaProducerService;
    private final LoginAuthRequestMapper mapper;
    private final GatewayProperties gatewayProperties;

    @Autowired
    public LoginAuthRequestHandler(SessionManager sessionManager, KafkaProducerService kafkaProducerService, LoginAuthRequestMapper mapper, GatewayProperties gatewayProperties) {
        this.sessionManager = sessionManager;
        this.kafkaProducerService = kafkaProducerService;
        this.mapper = mapper;
        this.gatewayProperties = gatewayProperties;
    }


    @Override
    public void handle(Session session, YunChargeMessage<LoginAuthRequest> message) {
        LoginAuthRequest request = message.getBody();
        log.info("接收到设备登录请求: {}", request);
        // 1. 处理登录逻辑，创建会话
        sessionManager.login(session.getChannel(), request.getPileCode());

        // 2. 将 DTO 转换为 Protobuf 格式
        var pbMessage = mapper.toProto(request);

        // 3. 将登录请求消息发送到 MQ，由 iot-admin-server 异步处理并回复登录响应
        kafkaProducerService.send(
                gatewayProperties.getKafka().getTopics().getUpstreamTopic(),
                request.getPileCode(),
                pbMessage
        );
    }
}
