package com.sailfish.gateway.adapter.in.web;

import com.sailfish.gateway.adapter.out.kafka.KafkaProducerService;
import com.sailfish.gateway.adapter.out.kafka.KafkaTopicManager;
import com.sailfish.gateway.grpc.test.Message;
import com.sailfish.gateway.grpc.test.TestMessageProto;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.CompletableFuture;

/**
 * 用于测试的 REST Controller
 *
 * @author sailfish
 */
@Slf4j
@RestController
@RequestMapping("/test")
public class TestController {

    private final KafkaProducerService kafkaProducerService;
    private final KafkaTopicManager kafkaTopicManager;

    public TestController(KafkaProducerService kafkaProducerService, KafkaTopicManager kafkaTopicManager) {
        this.kafkaProducerService = kafkaProducerService;
        this.kafkaTopicManager = kafkaTopicManager;
    }

    /**
     * 发送测试消息到上行 Topic
     * @param request 测试请求
     * @return 异步结果
     */
    @PostMapping("/send")
    public CompletableFuture<ResponseEntity<String>> sendTestMessage(@RequestBody TestRequest request) {
        String topic = kafkaTopicManager.getUpstreamTopic();
        String key = request.getDeviceId();

        // 将请求转换为 Protobuf 消息
        Message payload = Message.newBuilder()
                .setContent(request.getContent())
                .build();

        log.info("准备发送上行测试消息, Topic: {}, Key: {}, Content: {}", topic, key, request.getContent());

        return kafkaProducerService.send(topic, key, payload)
                .thenApply(v -> ResponseEntity.ok("发送上行测试消息成功 topic: " + topic))
                .exceptionally(ex -> {
                    log.error("发送上行测试消息失败, Topic: {}", topic, ex);
                    return ResponseEntity.status(500).body("Failed to send message: " + ex.getMessage());
                });
    }

    /**
     * 测试请求体
     */
    @Data
    public static class TestRequest {
        private String deviceId;
        private String content;
    }
}
