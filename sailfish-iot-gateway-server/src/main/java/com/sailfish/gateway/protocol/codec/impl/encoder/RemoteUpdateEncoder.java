package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.RemoteUpdate;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

@Component
@MessageCodec(frameType = (byte) 0x94)
public class RemoteUpdateEncoder implements IMessageEncoder<RemoteUpdate> {

    @Override
    public ByteBuf encode(RemoteUpdate dto) {
        // 创建缓冲区
        ByteBuf buffer = Unpooled.buffer();

        // 第一步：准备所有需要写入的数据
        byte[] pileCodeBytes = BCDUtil.stringToBcdBytes(dto.getPileCode(), 7);
        int pileType = dto.getPileType();
        int pilePower = dto.getPilePower();
        byte[] serverAddressBytes = padRight(dto.getUpgradeServerAddress(), 16);
        int serverPort = dto.getUpgradeServerPort();
        byte[] usernameBytes = padRight(dto.getUsername(), 16);
        byte[] passwordBytes = padRight(dto.getPassword(), 16);
        byte[] filePathBytes = padRight(dto.getFilePath(), 32);
        int executeControl = dto.getExecuteControl();
        int downloadTimeout = dto.getDownloadTimeout();

        // 第二步：按照协议顺序写入数据
        buffer.writeBytes(pileCodeBytes);
        buffer.writeByte(pileType);
        buffer.writeShort(pilePower);
        buffer.writeBytes(serverAddressBytes);
        buffer.writeShort(serverPort);
        buffer.writeBytes(usernameBytes);
        buffer.writeBytes(passwordBytes);
        buffer.writeBytes(filePathBytes);
        buffer.writeByte(executeControl);
        buffer.writeByte(downloadTimeout);

        return buffer;
    }

    private byte[] padRight(String s, int n) {
        byte[] bytes = s.getBytes(StandardCharsets.US_ASCII);
        if (bytes.length >= n) {
            return Arrays.copyOf(bytes, n);
        }
        byte[] newBytes = new byte[n];
        System.arraycopy(bytes, 0, newBytes, 0, bytes.length);
        return newBytes;
    }
}
