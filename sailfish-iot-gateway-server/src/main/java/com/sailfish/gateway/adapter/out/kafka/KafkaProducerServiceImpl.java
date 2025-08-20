package com.sailfish.gateway.adapter.out.kafka;

import com.google.protobuf.Message;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.header.internals.RecordHeader;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.util.concurrent.CompletableFuture;

/**
 * Kafka 生产者服务实现
 *
 * @author sailfish
 * @date 2024/7/26
 */
@Slf4j
@Service
public class KafkaProducerServiceImpl implements KafkaProducerService {

    private final KafkaTemplate<String, byte[]> kafkaTemplate;

    @Autowired
    public KafkaProducerServiceImpl(KafkaTemplate<String, byte[]> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    @Override
    public CompletableFuture<Void> send(String topic, String key, Message payload) {
        log.debug("Sending message to topic: {}, key: {}", topic, key);
        byte[] payloadBytes = payload.toByteArray();
        return kafkaTemplate.send(topic, key, payloadBytes)
                .thenAccept(result -> handleSuccess(result, payload))
                .exceptionally(ex -> {
                    handleFailure(topic, key, payload, ex);
                    return null;
                });
    }

    @Override
    public CompletableFuture<Void> send(String topic, String key, Message payload, String replyTo) {
        log.debug("Sending message to topic: {}, key: {}, replyTo: {}", topic, key, replyTo);
        byte[] payloadBytes = payload.toByteArray();
        ProducerRecord<String, byte[]> record = new ProducerRecord<>(topic, key, payloadBytes);
        record.headers().add(new RecordHeader("reply_to", replyTo.getBytes(StandardCharsets.UTF_8)));

        return kafkaTemplate.send(record)
                .thenAccept(result -> handleSuccess(result, payload))
                .exceptionally(ex -> {
                    handleFailure(topic, key, payload, ex);
                    return null;
                });
    }

    private void handleSuccess(SendResult<String, byte[]> result, Message originalMessage) {
        log.debug("Message sent successfully: {}", result.getRecordMetadata());
    }

    private void handleFailure(String topic, String key, Message payload, Throwable ex) {
        log.error("Failed to send message to topic: {}, key: {}, payload: {}", topic, key, payload, ex);
    }
}
