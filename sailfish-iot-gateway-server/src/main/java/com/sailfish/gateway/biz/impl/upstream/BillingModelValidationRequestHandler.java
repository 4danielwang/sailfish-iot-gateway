package com.sailfish.gateway.biz.impl.upstream;

import com.sailfish.gateway.adapter.out.kafka.KafkaProducerService;
import com.sailfish.gateway.adapter.out.kafka.mapper.BillingModelValidationRequestMapper;
import com.sailfish.gateway.biz.IUpstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.config.GatewayProperties;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.protocol.dto.upstream.BillingModelValidationRequest;
import com.sailfish.gateway.session.Session;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 计费模型验证请求处理器
 *
 * @author sailfish
 * @date 2024/7/26
 */
@Slf4j
@Component
@CommandHandler(frameType = 0x05)
public class BillingModelValidationRequestHandler implements IUpstreamCommandHandler<BillingModelValidationRequest> {

    private final KafkaProducerService kafkaProducerService;
    private final BillingModelValidationRequestMapper mapper;
    private final GatewayProperties gatewayProperties;

    @Autowired
    public BillingModelValidationRequestHandler(KafkaProducerService kafkaProducerService, BillingModelValidationRequestMapper mapper, GatewayProperties gatewayProperties) {
        this.kafkaProducerService = kafkaProducerService;
        this.mapper = mapper;
        this.gatewayProperties = gatewayProperties;
    }

    @Override
    public void handle(Session session, YunChargeMessage<BillingModelValidationRequest> message) {
        BillingModelValidationRequest request = message.getBody();
        log.info("接收到计费模型验证请求: {}", request);

        // 1. 将 DTO 转换为 Protobuf 格式
        var pbMessage = mapper.toProto(request);

        // 2. 将计费模型验证请求发送到 MQ，由 iot-admin-server 异步处理并回复验证结果
        kafkaProducerService.send(
                gatewayProperties.getKafka().getTopics().getUpstreamTopic(),
                request.getPileCode(),
                pbMessage
        );
    }
}
