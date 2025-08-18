package com.sailfish.gateway.config;

import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;

import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;

import com.sailfish.gateway.common.Constants;

/**
 * 线程池配置类
 * 
 * @author sailfish
 */
@Configuration
public class ThreadPoolConfig {

    private final GatewayProperties gatewayProperties;

    public ThreadPoolConfig(GatewayProperties gatewayProperties) {
        this.gatewayProperties = gatewayProperties;
    }

    /**
     * 业务处理线程池
     * 用于处理设备消息的业务逻辑，避免阻塞Netty的Worker线程
     */
    @Bean(Constants.ThreadPool.BUSINESS_EXECUTOR)
    @ConditionalOnMissingBean(name = Constants.ThreadPool.BUSINESS_EXECUTOR)
    public Executor businessExecutor() {
        ThreadPoolTaskExecutor executor = new ThreadPoolTaskExecutor();
        
        GatewayProperties.BusinessConfig.ThreadPoolConfig config = 
            gatewayProperties.getBusiness().getThreadPool();
        
        // 核心线程数
        executor.setCorePoolSize(config.getCoreSize());
        
        // 最大线程数
        executor.setMaxPoolSize(config.getMaxSize());
        
        // 队列容量
        executor.setQueueCapacity(config.getQueueCapacity());
        
        // 线程保活时间
        executor.setKeepAliveSeconds(config.getKeepAliveSeconds());
        
        // 线程名前缀
        executor.setThreadNamePrefix(config.getThreadNamePrefix());
        
        // 拒绝策略：调用者执行
        executor.setRejectedExecutionHandler(new ThreadPoolExecutor.CallerRunsPolicy());
        
        // 等待任务完成再关闭
        executor.setWaitForTasksToCompleteOnShutdown(true);
        
        // 最大等待时间
        executor.setAwaitTerminationSeconds(60);
        
        executor.initialize();
        
        return executor;
    }
}
