package com.sailfish.gateway.adapter.in.kafka;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.protocol.dto.upstream_ack.BillingModelValidationResponse;
import com.sailfish.gateway.session.Session;
import com.sailfish.gateway.session.SessionManager;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.Optional;

import static com.sailfish.gateway.common.Constants.FrameType.BILLING_MODEL_VERIFY_RESP;
import static com.sailfish.gateway.common.Constants.Kafka.DEVICE_ID_HEADER;

@Slf4j
@Component
public class DownstreamMessageListener {

    private final ObjectMapper objectMapper;
    private final SessionManager sessionManager;

    @Autowired
    public DownstreamMessageListener(ObjectMapper objectMapper, SessionManager sessionManager) {
        this.objectMapper = objectMapper;
        this.sessionManager = sessionManager;
    }

    @KafkaListener(topics = "#{kafkaTopicManager.getReplyToTopic()}", groupId = "sailfish-iot-gateway")
    public void listenForDownstreamMessages(ConsumerRecord<String, String> record) {
        try {
            String deviceId = new String(record.headers().lastHeader(DEVICE_ID_HEADER).value());
            String payload = record.value();
            log.info("收到下行Kafka消息: deviceId={}, payload={}", deviceId, payload);

            // 1. 查找设备会话
            Optional<Session> sessionOptional = sessionManager.getSessionByDeviceId(deviceId);
            if (sessionOptional.isEmpty() || !sessionOptional.get().isAuthenticated()) {
                log.warn("设备[{}]不在线或未认证，无法处理下行消息", deviceId);
                return;
            }
            Session session = sessionOptional.get();

            // TODO: 这里需要一个更通用的机制来根据消息类型反序列化为不同的DTO
            // 2. 解析和转换消息 (以0x06为例)
            BillingModelValidationResponse responseBody = objectMapper.readValue(payload, BillingModelValidationResponse.class);

            YunChargeMessage<BillingModelValidationResponse> message = new YunChargeMessage<BillingModelValidationResponse>()
                    .setFrameType(BILLING_MODEL_VERIFY_RESP)
                    .setSequenceNumber(session.getNextSequence())
                    .setBody(responseBody);

            // 3. 发送消息到设备
            session.getChannel().writeAndFlush(message);
            log.info("成功向下行设备[{}]发送消息: {}", deviceId, message);

        } catch (Exception e) {
            log.error("处理下行Kafka消息时发生错误", e);
        }
    }
}
