package com.sailfish.gateway.adapter.out.kafka;

import com.sailfish.gateway.config.GatewayProperties;
import lombok.Getter;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * 负责管理当前网关实例的 Kafka Topic 名称
 *
 * @author sailfish
 */
@Getter
@Component
public class KafkaTopicManager {

    private final GatewayProperties gatewayProperties;

    private String upstreamTopic;
    private String downstreamTopic;

    public KafkaTopicManager(GatewayProperties gatewayProperties) {
        this.gatewayProperties = gatewayProperties;
    }



    @PostConstruct
    private void init() {
        this.upstreamTopic = gatewayProperties.getKafka().getTopics().getUpstreamTopic();
        this.downstreamTopic = String.format(
                gatewayProperties.getKafka().getTopics().getDownstreamTopicPattern(),
                gatewayProperties.getInstanceId()
        );
    }
}
