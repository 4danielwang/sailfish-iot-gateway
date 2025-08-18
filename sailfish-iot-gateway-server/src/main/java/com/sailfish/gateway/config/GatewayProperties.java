package com.sailfish.gateway.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.validation.annotation.Validated;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * 网关配置属性类
 * 
 * @author sailfish
 */
@ConfigurationProperties(prefix = "gateway")
@Validated
public class GatewayProperties {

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

    // Getters and Setters
    public ServerConfig getServer() {
        return server;
    }

    public void setServer(ServerConfig server) {
        this.server = server;
    }

    public HeartbeatConfig getHeartbeat() {
        return heartbeat;
    }

    public void setHeartbeat(HeartbeatConfig heartbeat) {
        this.heartbeat = heartbeat;
    }

    public BusinessConfig getBusiness() {
        return business;
    }

    public void setBusiness(BusinessConfig business) {
        this.business = business;
    }

    public KafkaConfig getKafka() {
        return kafka;
    }

    public void setKafka(KafkaConfig kafka) {
        this.kafka = kafka;
    }

    /**
     * 服务器配置
     */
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

        // Getters and Setters
        public int getPort() {
            return port;
        }

        public void setPort(int port) {
            this.port = port;
        }

        public int getBossThreads() {
            return bossThreads;
        }

        public void setBossThreads(int bossThreads) {
            this.bossThreads = bossThreads;
        }

        public int getWorkerThreads() {
            return workerThreads;
        }

        public void setWorkerThreads(int workerThreads) {
            this.workerThreads = workerThreads;
        }

        public int getMaxConnections() {
            return maxConnections;
        }

        public void setMaxConnections(int maxConnections) {
            this.maxConnections = maxConnections;
        }

        public int getSoBacklog() {
            return soBacklog;
        }

        public void setSoBacklog(int soBacklog) {
            this.soBacklog = soBacklog;
        }

        public boolean isSoKeepAlive() {
            return soKeepAlive;
        }

        public void setSoKeepAlive(boolean soKeepAlive) {
            this.soKeepAlive = soKeepAlive;
        }

        public boolean isTcpNoDelay() {
            return tcpNoDelay;
        }

        public void setTcpNoDelay(boolean tcpNoDelay) {
            this.tcpNoDelay = tcpNoDelay;
        }
    }

    /**
     * 心跳配置
     */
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

        // Getters and Setters
        public int getReaderIdleTime() {
            return readerIdleTime;
        }

        public void setReaderIdleTime(int readerIdleTime) {
            this.readerIdleTime = readerIdleTime;
        }

        public int getWriterIdleTime() {
            return writerIdleTime;
        }

        public void setWriterIdleTime(int writerIdleTime) {
            this.writerIdleTime = writerIdleTime;
        }

        public int getAllIdleTime() {
            return allIdleTime;
        }

        public void setAllIdleTime(int allIdleTime) {
            this.allIdleTime = allIdleTime;
        }
    }

    /**
     * 业务配置
     */
    public static class BusinessConfig {
        
        /**
         * 线程池配置
         */
        @Valid
        @NotNull
        private ThreadPoolConfig threadPool = new ThreadPoolConfig();

        public ThreadPoolConfig getThreadPool() {
            return threadPool;
        }

        public void setThreadPool(ThreadPoolConfig threadPool) {
            this.threadPool = threadPool;
        }

        /**
         * 线程池配置
         */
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

            // Getters and Setters
            public int getCoreSize() {
                return coreSize;
            }

            public void setCoreSize(int coreSize) {
                this.coreSize = coreSize;
            }

            public int getMaxSize() {
                return maxSize;
            }

            public void setMaxSize(int maxSize) {
                this.maxSize = maxSize;
            }

            public int getQueueCapacity() {
                return queueCapacity;
            }

            public void setQueueCapacity(int queueCapacity) {
                this.queueCapacity = queueCapacity;
            }

            public int getKeepAliveSeconds() {
                return keepAliveSeconds;
            }

            public void setKeepAliveSeconds(int keepAliveSeconds) {
                this.keepAliveSeconds = keepAliveSeconds;
            }

            public String getThreadNamePrefix() {
                return threadNamePrefix;
            }

            public void setThreadNamePrefix(String threadNamePrefix) {
                this.threadNamePrefix = threadNamePrefix;
            }
        }
    }

    /**
     * Kafka配置
     */
    public static class KafkaConfig {
        
        /**
         * Topic配置
         */
        @Valid
        @NotNull
        private TopicsConfig topics = new TopicsConfig();

        public TopicsConfig getTopics() {
            return topics;
        }

        public void setTopics(TopicsConfig topics) {
            this.topics = topics;
        }

        /**
         * Topic配置
         */
        public static class TopicsConfig {
            
            /**
             * 上行数据Topic
             */
            @NotBlank
            private String upstreamData = "UPSTREAM_DATA_TOPIC";

            /**
             * 设备回复Topic
             */
            @NotBlank
            private String deviceReply = "DEVICE_REPLY_TOPIC";

            // Getters and Setters
            public String getUpstreamData() {
                return upstreamData;
            }

            public void setUpstreamData(String upstreamData) {
                this.upstreamData = upstreamData;
            }

            public String getDeviceReply() {
                return deviceReply;
            }

            public void setDeviceReply(String deviceReply) {
                this.deviceReply = deviceReply;
            }
        }
    }
}
