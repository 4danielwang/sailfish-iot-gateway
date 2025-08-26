package com.sailfish.admin.adapter.in.kafka;

import com.google.protobuf.InvalidProtocolBufferException;
import com.sailfish.gateway.grpc.test.Message;
import lombok.extern.slf4j.Slf4j;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.Acknowledgment;
import org.springframework.stereotype.Component;

/**
 * 消费来自网关的上行消息
 *
 * @author sailfish
 */
@Slf4j
@Component
public class UpstreamMessageConsumer {

    private static final String UPSTREAM_TOPIC = "UPSTREAM_DATA_TOPIC";

    /**
     * 监听上行数据 Topic
     *
     * @param record 消费到的记录
     * @param ack    手动确认机制
     */
    @KafkaListener(topics = UPSTREAM_TOPIC)
    public void consumeUpstreamData(ConsumerRecord<String, byte[]> record, Acknowledgment ack) {
        try {
            String deviceId = record.key();
            byte[] value = record.value();

            // 将字节数组反序列化为 Protobuf 对象
            // 注意：这里我们暂时使用 TestMessage 作为示例，您需要替换为实际上行消息的 Proto 类
            Message message = Message.parseFrom(value);

            log.info("接收到上行消息, Topic: {}, Partition: {}, Offset: {}, Key(deviceId): {}, Content: {}",
                    record.topic(), record.partition(), record.offset(), deviceId, message.getContent());

            // 在这里添加您的业务处理逻辑
            // 例如：将数据存储到数据库，或者进行实时分析等
            // ...

            // 业务处理成功后，手动确认消息
            ack.acknowledge();
            log.debug("上行消息处理完成并确认, Offset: {}", record.offset());

        } catch (InvalidProtocolBufferException e) {
            log.error("反序列化上行消息失败, Topic: {}, Offset: {}. 错误: {}", record.topic(), record.offset(), e.getMessage());
            // 对于无法解析的脏数据，我们直接确认掉，防止队列阻塞
            ack.acknowledge();
        } catch (Exception e) {
            log.error("处理上行消息时发生未知错误, Topic: {}, Offset: {}", record.topic(), record.offset(), e);
            // 发生业务异常时，我们选择不确认消息 (nack)，这样 Kafka 会在后续重新投递
            // 注意：这可能导致消息重复消费，下游业务逻辑需要保证幂等性
        }
    }
}
