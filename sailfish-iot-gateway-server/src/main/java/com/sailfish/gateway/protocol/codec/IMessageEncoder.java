package com.sailfish.gateway.protocol.codec;

import io.netty.buffer.ByteBuf;

/**
 * 消息体编码器接口
 *
 * @param <T> DTO 类型
 */
public interface IMessageEncoder<T> {

    /**
     * 将 DTO 对象编码成消息体 ByteBuf
     *
     * @param dto DTO 对象
     * @return 编码后的消息体
     */
    ByteBuf encode(T dto);
}