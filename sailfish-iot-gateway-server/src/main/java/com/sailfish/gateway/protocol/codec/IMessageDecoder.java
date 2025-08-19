package com.sailfish.gateway.protocol.codec;
    
import io.netty.buffer.ByteBuf;

public interface IMessageDecoder<T> {
    T decode(ByteBuf bodyBuffer);
}