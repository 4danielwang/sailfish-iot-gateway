package com.sailfish.gateway.config;

import com.sailfish.gateway.adapter.out.kafka.KafkaAdminService;
import com.sailfish.gateway.adapter.out.kafka.KafkaTopicManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Objects;

/**
 * 实例ID唯一性检查监听器
 * <p>
 * 通过监听 {@link ContextRefreshedEvent} 事件，确保在服务注册到 Nacos 之前，
 * 检查当前实例的 instance-id 是否唯一。如果发现重复，则抛出异常，阻止应用启动。
 *
 * @author sailfish
 */
@Component
public class InstanceIdCheckListener implements ApplicationListener<ContextRefreshedEvent> {

    private static final Logger log = LoggerFactory.getLogger(InstanceIdCheckListener.class);

    private final DiscoveryClient discoveryClient;
    private final String applicationName;
    private final String instanceId;
    private final KafkaAdminService kafkaAdminService;
    private final KafkaTopicManager kafkaTopicManager;


    /**
     * 通过构造器注入依赖，符合 Spring Boot 最佳实践。
     */
    public InstanceIdCheckListener(DiscoveryClient discoveryClient,
                                   @Value("${spring.application.name}") String applicationName,
                                   @Value("${gateway.instance-id}") String instanceId,
                                   KafkaAdminService kafkaAdminService, KafkaTopicManager kafkaTopicManager) {
        this.discoveryClient = discoveryClient;
        this.applicationName = applicationName;
        this.instanceId = instanceId;
        this.kafkaAdminService = kafkaAdminService;
        this.kafkaTopicManager = kafkaTopicManager;
    }

    /**
     * 处理 ContextRefreshedEvent 事件，在服务注册前执行检查逻辑。
     * @param event 上下文刷新事件
     */
    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        // 确保此逻辑仅在根应用上下文刷新时执行一次
        if (event.getApplicationContext().getParent() != null) {
            return;
        }

        if (!StringUtils.hasText(instanceId)) {
            log.error("`gateway.instance-id` 未配置，请检查配置文件。");
            throw new IllegalStateException("`gateway.instance-id` 未配置");
        }

        log.info("开始检查服务 '{}' 的 Nacos instance-id '{}' 是否唯一 (在服务注册前)", applicationName, instanceId);

        List<ServiceInstance> instances = discoveryClient.getInstances(applicationName);

        long count = instances.stream()
                .map(si -> si.getMetadata().get("instance-id"))
                .filter(id -> Objects.equals(instanceId, id))
                .count();

        // 在服务注册之前，任何匹配的 instance-id 都意味着重复
        if (count > 0) {
            log.error("服务 '{}' 的 instance-id '{}' 重复。一个或多个具有相同ID的实例已在Nacos中注册。请确保每个实例的 `gateway.instance-id` 是唯一的。",
                    applicationName, instanceId);
            // 抛出异常以阻止应用启动
            throw new IllegalStateException("gateway.instance-id已经注册到nacos " + instanceId);
        }

        log.info("Nacos instance-id '{}' 唯一性检查通过，应用将继续进行服务注册。", instanceId);

        initializeKafkaTopics();
    }

    private void initializeKafkaTopics() {
        log.info("开始初始化 Kafka Topics...");
        String upstreamTopic = kafkaTopicManager.getUpstreamTopic();
        String downstreamTopic = kafkaTopicManager.getDownstreamTopic();

        // 这些值未来可以提取到配置文件中
        int upstreamPartitions = 4;
        short replicationFactor = 1; // 本地开发环境设置为1
        int downstreamPartitions = 1;

        kafkaAdminService.createTopicIfNotExist(upstreamTopic, upstreamPartitions, replicationFactor);
        kafkaAdminService.createTopicIfNotExist(downstreamTopic, downstreamPartitions, replicationFactor);
        log.info("Kafka Topics 初始化完成。");
    }
}
