package com.sailfish.gateway.biz.impl.upstream;

import com.sailfish.gateway.adapter.out.kafka.KafkaProducerService;
import com.sailfish.gateway.adapter.out.kafka.mapper.TransactionRecordMapper;
import com.sailfish.gateway.biz.IUpstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.config.GatewayProperties;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.protocol.dto.upstream.TransactionRecord;
import com.sailfish.gateway.session.Session;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 交易记录处理器
 *
 * @author sailfish
 * @date 2024/7/26
 */
@Slf4j
@Component
@CommandHandler(frameType = 0x3B)
public class TransactionRecordHandler implements IUpstreamCommandHandler<TransactionRecord> {

    private final KafkaProducerService kafkaProducerService;
    private final TransactionRecordMapper mapper;
    private final GatewayProperties gatewayProperties;

    @Autowired
    public TransactionRecordHandler(KafkaProducerService kafkaProducerService, TransactionRecordMapper mapper, GatewayProperties gatewayProperties) {
        this.kafkaProducerService = kafkaProducerService;
        this.mapper = mapper;
        this.gatewayProperties = gatewayProperties;
    }

    @Override
    public void handle(Session session, YunChargeMessage<TransactionRecord> message) {
        TransactionRecord request = message.getBody();
        log.info("接收到交易记录: {}", request);

        // 1. 将 DTO 转换为 Protobuf 格式
        var pbMessage = mapper.toProto(request);

        // 2. 调用 KafkaProducerService 将消息发送到 UPSTREAM_DATA_TOPIC
        //    根据 async-mq.md 设计，需要附带 reply_to 字段
        // TODO: 从 Nacos 或配置中获取当前网关实例的专属下行 topic
        String replyToTopic = "DOWNSTREAM_TOPIC_" + gatewayProperties.getServer().getPort(); // 示例
        kafkaProducerService.send(
                gatewayProperties.getKafka().getTopics().getUpstreamTopic(),
                request.getPileCode(),
                pbMessage,
                replyToTopic
        );

        // 3. 等待业务系统通过 Kafka 异步回复 0x40 交易记录确认消息
    }
}
