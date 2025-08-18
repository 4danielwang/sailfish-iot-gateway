package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream_ack.RemoteUpdateReply;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = (byte) 0x93)
public class RemoteUpdateReplyCodec implements IMessageBodyCodec<RemoteUpdateReply> {
    @Override
    public RemoteUpdateReply decode(ByteBuf bodyBuffer) {
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        byte updateStatus = bodyBuffer.readByte();
        return new RemoteUpdateReply(pileCode, updateStatus);
    }

    @Override
    public ByteBuf encode(RemoteUpdateReply msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeByte(msg.getUpdateStatus());
        return buffer;
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
