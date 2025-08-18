package com.sailfish.gateway.common.annotation;

import org.springframework.stereotype.Component;
import java.lang.annotation.*;

/**
 * 消息体编解码器注解，用于标识特定的消息体编解码器处理的帧类型
 *
 * @author sailfish
 */
@Target(ElementType.TYPE)
@Retention(RetentionPolicy.RUNTIME)
@Documented
@Component
public @interface MessageCodec {

    /**
     * 帧类型编号（对应协议中的帧类型字段）
     */
    byte frameType();
}
