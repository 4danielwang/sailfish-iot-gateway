package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream_ack.RemoteStartCommandReply;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x33)
public class RemoteStartCommandReplyCodec implements IMessageBodyCodec<RemoteStartCommandReply> {
    @Override
    public RemoteStartCommandReply decode(ByteBuf bodyBuffer) {
        String transactionNo = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 16));
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        byte gunNo = bodyBuffer.readByte();
        byte startResult = bodyBuffer.readByte();
        byte failReason = bodyBuffer.readByte();
        return new RemoteStartCommandReply(transactionNo, pileCode, gunNo, startResult, failReason);
    }

    @Override
    public ByteBuf encode(RemoteStartCommandReply msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getTransactionNo(), 16));
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeByte(BCDUtil.intToBcdByte(msg.getGunNo()));
        buffer.writeByte(BCDUtil.intToBcdByte(msg.getStartResult()));
        buffer.writeByte(msg.getFailReason());
        return buffer;
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
