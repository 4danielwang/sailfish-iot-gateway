package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream.RemoteUpdate;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = (byte) 0x94, direction = MessageDirection.DOWNSTREAM)
public class RemoteUpdateCodec implements IMessageBodyCodec<RemoteUpdate> {
    @Override
    public RemoteUpdate decode(ByteBuf bodyBuffer) {
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        byte pileType = bodyBuffer.readByte();
        int pilePower = bodyBuffer.readShort();
        String serverAddress = new String(readBytes(bodyBuffer, 16), StandardCharsets.US_ASCII).trim();
        int serverPort = bodyBuffer.readShort();
        String username = new String(readBytes(bodyBuffer, 16), StandardCharsets.US_ASCII).trim();
        String password = new String(readBytes(bodyBuffer, 16), StandardCharsets.US_ASCII).trim();
        String filePath = new String(readBytes(bodyBuffer, 32), StandardCharsets.US_ASCII).trim();
        byte control = bodyBuffer.readByte();
        byte downloadTimeout = bodyBuffer.readByte();

        return new RemoteUpdate(pileCode, pileType, pilePower, serverAddress, serverPort, username, password, filePath, control, downloadTimeout);
    }

    @Override
    public ByteBuf encode(RemoteUpdate msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeByte(msg.getPileType());
        buffer.writeShort(msg.getPilePower());
        buffer.writeBytes(padRight(msg.getServerAddress(), 16));
        buffer.writeShort(msg.getServerPort());
        buffer.writeBytes(padRight(msg.getUsername(), 16));
        buffer.writeBytes(padRight(msg.getPassword(), 16));
        buffer.writeBytes(padRight(msg.getFilePath(), 32));
        buffer.writeByte(msg.getControl());
        buffer.writeByte(msg.getDownloadTimeout());
        return buffer;
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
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
