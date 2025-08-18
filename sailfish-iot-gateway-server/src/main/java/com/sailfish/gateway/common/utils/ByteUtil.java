package com.sailfish.gateway.common.utils;

import io.netty.buffer.ByteBuf;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;

/**
 * 字节工具类
 * 
 * @author sailfish
 */
public class ByteUtil {
    
    public ByteUtil() {
    }

    public static byte[] stringToBytes(String string) {
        return string.getBytes(StandardCharsets.UTF_8);
    }

    public static String bytesToString(byte[] data) {
        return new String(data, StandardCharsets.UTF_8);
    }

    public static byte[] longToBytes(long x) {
        ByteBuffer longBuffer = ByteBuffer.allocate(Long.BYTES);
        longBuffer.putLong(0, x);
        return longBuffer.array();
    }

    public static long bytesToLong(byte[] bytes) {
        return ByteBuffer.wrap(bytes).getLong();
    }


    /**
     * ByteBuf转byte数组
     *
     * @param byteBuf–––
     * @return
     */
    public static byte[] toBytes(ByteBuf byteBuf) {
        int msgLength = byteBuf.readableBytes();
        byte[] bytes = new byte[msgLength];
        byteBuf.readBytes(bytes);
        return bytes;
    }
}
