package com.sailfish.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import java.util.UUID;

/**
 * 网关配置属性类
 * 
 * @author sailfish
 */
@ConfigurationProperties(prefix = "gateway")
@Validated
@Data
public class GatewayProperties {

    /**
     * 当前服务实例的唯一ID
     */
    @NotBlank
    private String instanceId;

    /**
     * 服务器配置
     */
    @Valid
    @NotNull
    private ServerConfig server = new ServerConfig();

    /**
     * 心跳配置
     */
    @Valid
    @NotNull
    private HeartbeatConfig heartbeat = new HeartbeatConfig();

    /**
     * 业务线程池配置
     */
    @Valid
    @NotNull
    private BusinessConfig business = new BusinessConfig();

    /**
     * Kafka配置
     */
    @Valid
    @NotNull
    private KafkaConfig kafka = new KafkaConfig();


    /**
     * 服务器配置
     */
    @Data
    public static class ServerConfig {
        
        /**
         * 服务端口
         */
        @Min(1024)
        @Max(65535)
        private int port = 9999;

        /**
         * Boss线程数
         */
        @Min(1)
        @Max(10)
        private int bossThreads = 1;

        /**
         * Worker线程数
         */
        @Min(1)
        @Max(100)
        private int workerThreads = Runtime.getRuntime().availableProcessors() * 2;

        /**
         * 最大连接数
         */
        @Min(100)
        @Max(100000)
        private int maxConnections = 10000;

        /**
         * SO_BACKLOG参数
         */
        @Min(128)
        @Max(65535)
        private int soBacklog = 1024;

        /**
         * SO_KEEPALIVE参数
         */
        private boolean soKeepAlive = true;

        /**
         * TCP_NODELAY参数
         */
        private boolean tcpNoDelay = true;
    }

    /**
     * 心跳配置
     */
    @Data
    public static class HeartbeatConfig {
        
        /**
         * 读空闲时间（秒）
         */
        @Min(0)
        @Max(3600)
        private int readerIdleTime = 300;

        /**
         * 写空闲时间（秒）
         */
        @Min(0)
        @Max(3600)
        private int writerIdleTime = 0;

        /**
         * 读写空闲时间（秒）
         */
        @Min(0)
        @Max(3600)
        private int allIdleTime = 0;

    }

    /**
     * 业务配置
     */
    @Data
    public static class BusinessConfig {
        
        /**
         * 线程池配置
         */
        @Valid
        @NotNull
        private ThreadPoolConfig threadPool = new ThreadPoolConfig();

        /**
         * 线程池配置
         */
        @Data
        public static class ThreadPoolConfig {
            
            /**
             * 核心线程数
             */
            @Min(1)
            @Max(200)
            private int coreSize = 16;

            /**
             * 最大线程数
             */
            @Min(1)
            @Max(500)
            private int maxSize = 32;

            /**
             * 队列容量
             */
            @Min(10)
            @Max(10000)
            private int queueCapacity = 1000;

            /**
             * 线程保活时间（秒）
             */
            @Min(10)
            @Max(600)
            private int keepAliveSeconds = 60;

            /**
             * 线程名前缀
             */
            @NotBlank
            private String threadNamePrefix = "gateway-biz-";
        }
    }

    /**
     * Kafka配置
     */
    @Data
    public static class KafkaConfig {
        
        /**
         * Topic配置
         */
        @Valid
        @NotNull
        private TopicsConfig topics = new TopicsConfig();

        /**
         * Topic配置
         */
        @Data
        public static class TopicsConfig {
            
            /**
             * 上行数据Topic
             */
            @NotBlank
            private String upstreamTopic = "UPSTREAM_DATA_TOPIC";

            /**
             * 下行数据Topic模板, %s 将被替换为 instanceId
             */
            @NotBlank
            private String downstreamTopicPattern = "DOWNSTREAM_DATA_TOPIC_%s";
        }
    }
}
