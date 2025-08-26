package com.sailfish.gateway.biz.impl.upstream;

import com.sailfish.gateway.adapter.out.kafka.KafkaProducerService;
import com.sailfish.gateway.adapter.out.kafka.mapper.HeartbeatRequestMapper;
import com.sailfish.gateway.biz.IUpstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.config.GatewayProperties;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.protocol.dto.upstream.HeartbeatRequest;
import com.sailfish.gateway.session.Session;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * @author sailfish
 * @date 2024/7/26
 */
@Slf4j
@Component
@CommandHandler(frameType = 0x03)
public class HeartbeatRequestHandler implements IUpstreamCommandHandler<HeartbeatRequest> {

    private final KafkaProducerService kafkaProducerService;
    private final HeartbeatRequestMapper mapper;
    private final GatewayProperties gatewayProperties;

    @Autowired
    public HeartbeatRequestHandler(KafkaProducerService kafkaProducerService, HeartbeatRequestMapper mapper, GatewayProperties gatewayProperties) {
        this.kafkaProducerService = kafkaProducerService;
        this.mapper = mapper;
        this.gatewayProperties = gatewayProperties;
    }

    @Override
    public void handle(Session session, YunChargeMessage<HeartbeatRequest> message) {
        HeartbeatRequest request = message.getBody();
        log.debug("接收到设备心跳: {}", request);

        // 1. 更新会话的最后心跳时间
        session.updateLastHeartbeatTime();

        // 2. 将 DTO 转换为 Protobuf 格式
        var pbMessage = mapper.toProto(request);

        // 3. 将心跳消息（包含枪状态等）发送到 MQ，由 iot-admin-server 异步处理并回复心跳响应
        kafkaProducerService.send(
                gatewayProperties.getKafka().getTopics().getUpstreamTopic(),
                request.getPileCode(),
                pbMessage
        );
    }
}
