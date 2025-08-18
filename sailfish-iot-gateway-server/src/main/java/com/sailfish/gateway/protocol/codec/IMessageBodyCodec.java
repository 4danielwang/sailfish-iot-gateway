package com.sailfish.gateway.protocol.codec;

import io.netty.buffer.ByteBuf;

/**
 * 消息体编解码器接口
 *
 * @param <T> DTO 类型
 */
public interface IMessageBodyCodec<T> {

    /**
     * 将消息体 ByteBuf 解码成 DTO 对象
     *
     * @param bodyBuffer 消息体
     * @return 解码后的 DTO
     */
    T decode(ByteBuf bodyBuffer);

    /**
     * 将 DTO 对象编码成消息体 ByteBuf
     *
     * @param dto DTO 对象
     * @return 编码后的消息体
     */
    ByteBuf encode(T dto);
}
