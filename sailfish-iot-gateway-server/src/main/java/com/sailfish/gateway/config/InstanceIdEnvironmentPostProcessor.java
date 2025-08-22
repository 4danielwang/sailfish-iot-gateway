
package com.sailfish.gateway.config;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.env.EnvironmentPostProcessor;
import org.springframework.core.env.ConfigurableEnvironment;
import org.springframework.core.env.PropertiesPropertySource;

import java.util.Properties;
import java.util.UUID;

/**
 * 一个 EnvironmentPostProcessor，用于在 Spring 环境中动态添加网关实例ID。
 * <p>
 * 此处理器在 Spring Boot 启动的早期阶段运行，确保 instance-id 属性
 * 在被其他组件（如 Nacos Discovery Client）需要之前就已经可用。
 * 这是比在 main 方法中设置更优雅、更符合 Spring Boot 习惯的方式。
 */
public class InstanceIdEnvironmentPostProcessor implements EnvironmentPostProcessor {

    private static final String PROPERTY_SOURCE_NAME = "gatewayInstanceId";
    private static final String INSTANCE_ID_PROPERTY = "gateway.instance-id";

    @Override
    public void postProcessEnvironment(ConfigurableEnvironment environment, SpringApplication application) {
        // 生成唯一的实例ID
        String instanceId = UUID.randomUUID().toString().replace("-", "");

        // 创建一个 Properties 对象并放入我们的动态属性
        Properties props = new Properties();
        props.put(INSTANCE_ID_PROPERTY, instanceId);

        // 将其作为一个 PropertySource 添加到 Spring Environment 中
        // addFirst 确保它的优先级较高，不易被其他配置覆盖
        environment.getPropertySources().addFirst(new PropertiesPropertySource(PROPERTY_SOURCE_NAME, props));
    }
}
