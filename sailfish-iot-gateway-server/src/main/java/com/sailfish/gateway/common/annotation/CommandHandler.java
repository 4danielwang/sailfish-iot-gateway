package com.sailfish.gateway.common.annotation;

import com.sailfish.gateway.common.enums.MessageDirection;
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
     * 帧类型编号（对应协议中的帧类型字段），主要用于上行消息。
     */
    byte frameType();

    /**
     * 消息方向，默认为上行。
     *
     * @return 消息方向
     */
    MessageDirection direction() default MessageDirection.UPSTREAM;

    /**
     * 指令名称
     */
    String desc() default "";
}
