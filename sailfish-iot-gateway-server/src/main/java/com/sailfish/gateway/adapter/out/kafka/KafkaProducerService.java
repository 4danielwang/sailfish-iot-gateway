package com.sailfish.gateway.adapter.out.kafka;

import com.google.protobuf.Message;

import java.util.concurrent.CompletableFuture;

/**
 * Kafka 生产者服务接口
 *
 * @author sailfish
 * @date 2024/7/26
 */
public interface KafkaProducerService {

    /**
     * 发送 Kafka 消息 (fire and forget)
     *
     * @param topic   主题
     * @param key     消息键
     * @param payload 消息体 (Protobuf Message)
     * @return a CompletableFuture that will be completed when the record has been acknowledged by the server
     */
    CompletableFuture<Void> send(String topic, String key, Message payload);

    /**
     * 发送带 reply_to 头的 Kafka 消息，用于请求-响应模式
     *
     * @param topic    主题
     * @param key      消息键
     * @param payload  消息体 (Protobuf Message)
     * @param replyTo  回复的主题
     * @return a CompletableFuture that will be completed when the record has been acknowledged by the server
     */
    CompletableFuture<Void> send(String topic, String key, Message payload, String replyTo);
}
