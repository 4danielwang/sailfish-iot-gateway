package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.upstream_ack.RemoteRebootReply;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;
import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = (byte) 0x91, direction = MessageDirection.UPSTREAM_REPLY)
public class RemoteRebootReplyCodec implements IMessageBodyCodec<RemoteRebootReply> {
    @Override
    public RemoteRebootReply decode(ByteBuf bodyBuffer) {
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        byte result = bodyBuffer.readByte();
        return new RemoteRebootReply(pileCode, result);
    }

    @Override
    public ByteBuf encode(RemoteRebootReply msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeByte(msg.getResult());
        return buffer;
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
