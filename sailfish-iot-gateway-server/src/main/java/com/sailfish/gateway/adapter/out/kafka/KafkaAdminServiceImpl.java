package com.sailfish.gateway.adapter.out.kafka;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.admin.AdminClient;
import org.apache.kafka.clients.admin.NewTopic;
import org.apache.kafka.common.errors.TopicExistsException;
import org.springframework.kafka.core.KafkaAdmin;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/**
 * Kafka Admin 服务实现
 *
 * @author sailfish
 */
@Slf4j
@Service
public class KafkaAdminServiceImpl implements KafkaAdminService {

    private final KafkaAdmin kafkaAdmin;

    public KafkaAdminServiceImpl(KafkaAdmin kafkaAdmin) {
        this.kafkaAdmin = kafkaAdmin;
    }

    @Override
    public void createTopicIfNotExist(String topicName, int numPartitions, short replicationFactor) {
        try (AdminClient adminClient = AdminClient.create(kafkaAdmin.getConfigurationProperties())) {
            Set<String> existingTopics = adminClient.listTopics().names().get();
            if (!existingTopics.contains(topicName)) {
                log.info("Topic '{}' 不存在，开始创建...", topicName);
                NewTopic newTopic = new NewTopic(topicName, numPartitions, replicationFactor);
                adminClient.createTopics(Collections.singleton(newTopic)).all().get();
                log.info("Topic '{}' 创建成功，分区数: {}, 副本因子: {}", topicName, numPartitions, replicationFactor);
            } else {
                log.debug("Topic '{}' 已存在，无需创建。", topicName);
            }
        } catch (ExecutionException e) {
            if (e.getCause() instanceof TopicExistsException) {
                log.warn("Topic '{}' 在并发创建场景下已存在，操作安全。", topicName);
            } else {
                log.error("创建 Topic '{}' 失败", topicName, e);
                throw new RuntimeException("创建 Topic '" + topicName + "' 失败", e);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            log.error("创建 Topic '{}' 线程被中断", topicName, e);
            throw new RuntimeException("创建 Topic '" + topicName + "' 线程被中断", e);
        }
    }
}
