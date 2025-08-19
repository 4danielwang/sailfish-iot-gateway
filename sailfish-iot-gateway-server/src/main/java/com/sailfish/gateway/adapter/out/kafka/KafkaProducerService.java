package com.sailfish.gateway.adapter.out.kafka;

import java.util.Map;

/**
 * Kafka 生产者服务接口，用于向上游 Topic 发送消息
 *
 * @author sailfish
 * @date 2024/7/3 12:15
 */
public interface KafkaProducerService {

    /**
     * 发送上行数据到指定的 Kafka Topic
     *
     * @param topic   目标 Topic
     * @param deviceId 设备ID，将作为消息的 Key
     * @param payload 消息体，通常是网关内部的 DTO 对象
     */
    void sendMessage(String topic, String deviceId, Object payload);

    /**
     * 发送上行数据到指定的 Kafka Topic，并附带自定义消息头
     *
     * @param topic   目标 Topic
     * @param deviceId 设备ID，将作为消息的 Key
     * @param payload 消息体
     * @param headers 自定义消息头
     */
    void sendMessage(String topic, String deviceId, Object payload, Map<String, byte[]> headers);
}
