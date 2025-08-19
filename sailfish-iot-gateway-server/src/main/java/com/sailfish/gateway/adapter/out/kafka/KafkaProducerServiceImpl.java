package com.sailfish.gateway.adapter.out.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.messaging.Message;
import org.springframework.messaging.support.MessageBuilder;
import org.springframework.kafka.support.KafkaHeaders;

import java.util.Map;

/**
 * Kafka 生产者服务实现
 *
 * @author sailfish
 * @date 2024/7/3 12:18
 */
@Slf4j
@Service
public class KafkaProducerServiceImpl implements KafkaProducerService {

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    @Autowired
    public KafkaProducerServiceImpl(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void sendMessage(String topic, String deviceId, Object payload) {
        sendMessage(topic, deviceId, payload, null);
    }

    @Override
    public void sendMessage(String topic, String deviceId, Object payload, Map<String, byte[]> headers) {
        try {
            String jsonPayload = objectMapper.writeValueAsString(payload);
            MessageBuilder<String> messageBuilder = MessageBuilder
                    .withPayload(jsonPayload)
                    .setHeader(KafkaHeaders.TOPIC, topic)
                    .setHeader(KafkaHeaders.KEY, deviceId);

            if (headers != null && !headers.isEmpty()) {
                headers.forEach(messageBuilder::setHeader);
            }

            Message<String> message = messageBuilder.build();
            kafkaTemplate.send(message);

            log.info("成功发送消息到Kafka Topic[{}], Key[{}], Headers[{}], Payload: {}", topic, deviceId, headers, jsonPayload);
        } catch (JsonProcessingException e) {
            log.error("序列化消息失败，Topic[{}], Payload: {}", topic, payload, e);
        } catch (Exception e) {
            log.error("发送消息到Kafka失败，Topic[{}], Key[{}], Payload: {}", topic, deviceId, payload, e);
        }
    }
}
