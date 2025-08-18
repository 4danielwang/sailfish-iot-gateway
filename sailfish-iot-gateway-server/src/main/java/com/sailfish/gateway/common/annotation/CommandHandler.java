package com.sailfish.gateway.common.annotation;

import org.springframework.stereotype.Component;

import java.lang.annotation.*;

/**
 * 业务命令处理器注解，用于标识特定的业务逻辑处理器对应的帧类型和消息方向
 *
 * @author sailfish
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component
public @interface CommandHandler {

    /**
     * 帧类型编号（对应协议中的帧类型字段）
     */
    byte frameType();
}