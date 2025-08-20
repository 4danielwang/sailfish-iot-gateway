package com.sailfish.admin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.apache.dubbo.config.spring.context.annotation.EnableDubbo;

@SpringBootApplication
@EnableDubbo
public class SailfishIotAdminServerApplication {

    public static void main(String[] args) {
        SpringApplication.run(SailfishIotAdminServerApplication.class, args);
    }

}
