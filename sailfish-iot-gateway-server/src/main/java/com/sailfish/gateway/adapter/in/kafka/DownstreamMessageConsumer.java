package com.sailfish.gateway.adapter.in.kafka;

import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

/**
 * 消费下行消息
 *
 * @author sailfish
 */
@Slf4j
@Component
public class DownstreamMessageConsumer {

    /**
     * 监听当前网关实例的下行数据Topic
     * <p>
     * 使用 SpEL 表达式 `@kafkaTopicManager.getDownstreamTopic()` 从 Bean 中动态获取 Topic 名称。
     * `#{...}` 表示这是一个 SpEL 表达式。
     *
     * @param record 消费到的记录
     * @param ack    手动确认机制
     */
    @KafkaListener(topics = "#{@kafkaTopicManager.getDownstreamTopic()}",
            groupId = "${spring.kafka.consumer.group-id}")
    public void consumeDownstreamData(ConsumerRecord<String, byte[]> record, Acknowledgment ack) {
        try {
            String key = record.key();
            byte[] value = record.value();
            log.info("接收到下行消息, Topic: {}, Partition: {}, Offset: {}, Key: {}",
                    record.topic(), record.partition(), record.offset(), key);

            // 在这里添加你的业务处理逻辑
            // 例如：根据 key (可能是设备ID) 找到对应的设备连接，然后将消息转发给设备
            // ...

            // 业务处理成功后，手动确认消息
            ack.acknowledge();
            log.debug("消息处理完成并确认, Offset: {}", record.offset());

        } catch (Exception e) {
            log.error("处理下行消息时发生错误, Topic: {}, Offset: {}", record.topic(), record.offset(), e);
            // 发生异常时，我们选择不确认消息 (nack)，这样 Kafka 会在后续重新投递
            // 注意：这可能导致消息重复消费，下游业务逻辑需要保证幂等性
        }
    }
}
