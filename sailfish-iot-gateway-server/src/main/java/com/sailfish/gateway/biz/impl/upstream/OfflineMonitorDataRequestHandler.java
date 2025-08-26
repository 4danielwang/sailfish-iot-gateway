package com.sailfish.gateway.biz.impl.upstream;

import com.sailfish.gateway.adapter.out.kafka.KafkaProducerService;
import com.sailfish.gateway.adapter.out.kafka.mapper.OfflineMonitorDataRequestMapper;
import com.sailfish.gateway.biz.IUpstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.config.GatewayProperties;
import com.sailfish.gateway.protocol.dto.upstream.OfflineMonitorDataRequest;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.session.Session;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 离线监测数据上报处理器
 *
 * @author sailfish
 * @date 2024/7/26
 */
@Slf4j
@Component
@CommandHandler(frameType = 0x13)
public class OfflineMonitorDataRequestHandler implements IUpstreamCommandHandler<OfflineMonitorDataRequest> {

    private final KafkaProducerService kafkaProducerService;
    private final OfflineMonitorDataRequestMapper mapper;
    private final GatewayProperties gatewayProperties;

    @Autowired
    public OfflineMonitorDataRequestHandler(KafkaProducerService kafkaProducerService, OfflineMonitorDataRequestMapper mapper, GatewayProperties gatewayProperties) {
        this.kafkaProducerService = kafkaProducerService;
        this.mapper = mapper;
        this.gatewayProperties = gatewayProperties;
    }

    @Override
    public void handle(Session session, YunChargeMessage<OfflineMonitorDataRequest> message) {
        OfflineMonitorDataRequest request = message.getBody();
        log.info("接收到离线监测数据: {}", request);

        // 1. 将 DTO 转换为 Protobuf 格式
        var pbMessage = mapper.toProto(request);

        // 2. 调用 KafkaProducerService 将消息发送到 UPSTREAM_DATA_TOPIC
        kafkaProducerService.send(
                gatewayProperties.getKafka().getTopics().getUpstreamTopic(),
                request.getPileCode(),
                pbMessage
        );

        // 3. 此消息为 "fire and forget"，无需回复设备
    }
}
