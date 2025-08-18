package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.upstream_ack.RemoteStopCommandReply;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;
import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x35, direction = MessageDirection.UPSTREAM_REPLY)
public class RemoteStopCommandReplyCodec implements IMessageBodyCodec<RemoteStopCommandReply> {
    @Override
    public RemoteStopCommandReply decode(ByteBuf bodyBuffer) {
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        byte gunNo = bodyBuffer.readByte();
        byte stopResult = bodyBuffer.readByte();
        byte failReason = bodyBuffer.readByte();
        return new RemoteStopCommandReply(pileCode, gunNo, stopResult, failReason);
    }

    @Override
    public ByteBuf encode(RemoteStopCommandReply msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeByte(BCDUtil.intToBcdByte(msg.getGunNo()));
        buffer.writeByte(BCDUtil.intToBcdByte(msg.getStopResult()));
        buffer.writeByte(msg.getFailReason());
        return buffer;
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
