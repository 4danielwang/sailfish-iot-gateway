package com.sailfish.gateway.adapter.out.kafka;

/**
 * Kafka Admin 服务，用于管理 Topic
 *
 * @author sailfish
 */
public interface KafkaAdminService {

    /**
     * 如果 Topic 不存在，则创建它
     *
     * @param topicName     Topic 名称
     * @param numPartitions 分区数
     * @param replicationFactor 副本因子
     */
    void createTopicIfNotExist(String topicName, int numPartitions, short replicationFactor);
}
