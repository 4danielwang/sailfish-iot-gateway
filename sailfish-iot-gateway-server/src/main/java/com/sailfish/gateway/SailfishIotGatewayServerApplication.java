package com.sailfish.gateway;

import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.kafka.annotation.EnableKafka;

import com.sailfish.gateway.config.GatewayProperties;
import org.springframework.scheduling.annotation.EnableAsync;

/**
 * Sailfish IoT Gateway Server 主启动类
 *
 * @author sailfish
 */
@SpringBootApplication
@EnableConfigurationProperties(GatewayProperties.class)
@EnableDiscoveryClient
@EnableKafka
@EnableDubbo
@EnableAsync
public class SailfishIotGatewayServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SailfishIotGatewayServerApplication.class, args);
    }
}
