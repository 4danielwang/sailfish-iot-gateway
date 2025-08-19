package com.sailfish.gateway.adapter.out.kafka;

import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.UUID;

import static com.sailfish.gateway.common.Constants.Kafka.DOWNSTREAM_REPLY_TOPIC_PREFIX;

/**
 * 负责管理当前网关实例的 Kafka Topic 名称
 *
 * @author sailfish
 */
@Component
public class KafkaTopicManager {

    private String replyToTopic;

    @PostConstruct
    private void init() {
        // 生成一个此实例唯一的Topic名称
        replyToTopic = DOWNSTREAM_REPLY_TOPIC_PREFIX + UUID.randomUUID().toString();
    }

    /**
     * 获取当前网关实例用于接收下行响应的Topic名称
     *
     * @return 唯一的Topic名称
     */
    public String getReplyToTopic() {
        return replyToTopic;
    }
}
