package com.sailfish.gateway.adapter.in.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
public class DownstreamMessageListener {

    @KafkaListener(topics = "${gateway.kafka.topics.downstream-topic}", groupId = "default")
    public void listen(String message) {
        log.info("Received downstream message: {}", message);
        // TODO:  后续在这里实现从 kafka 接收消息，下发指令的业务逻辑。可以参考 DeviceControlServiceImpl 的实现
    }
}
