package com.sailfish.gateway.common.annotation;

import com.sailfish.gateway.common.enums.MessageDirection;

import java.lang.annotation.*;

/**
 * 云快充协议命令注解
 * 用于标识命令的帧类型、消息方向、处理策略等信息
 *
 * @author sailfish
 */
@Target({ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Documented
public @interface YunChargeCommand {

    /**
     * 帧类型编号（对应协议中的帧类型字段）
     */
    byte frameType();

    /**
     * 消息方向
     */
    MessageDirection direction();

    /**
     * 命令描述
     */
    String description() default "";

    /**
     * 是否需要回复
     */
    boolean needReply() default false;
}
