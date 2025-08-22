package com.sailfish.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDubbo
@EnableDiscoveryClient
public class SailfishIotAdminServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SailfishIotAdminServerApplication.class, args);
    }

}
