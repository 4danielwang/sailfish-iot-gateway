package com.sailfish.gateway.adapter.out.kafka;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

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
        try {
            String jsonPayload = objectMapper.writeValueAsString(payload);
            kafkaTemplate.send(topic, deviceId, jsonPayload);
            log.info("成功发送消息到Kafka Topic[{}], Key[{}], Payload: {}", topic, deviceId, jsonPayload);
        } catch (JsonProcessingException e) {
            log.error("序列化消息失败，Topic[{}], Payload: {}", topic, payload, e);
        } catch (Exception e) {
            log.error("发送消息到Kafka失败，Topic[{}], Key[{}], Payload: {}", topic, deviceId, payload, e);
        }
    }
}
