package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream.RemoteStopCommandRequest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;
import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x36, direction = MessageDirection.DOWNSTREAM)
public class RemoteStopCommandRequestCodec implements IMessageBodyCodec<RemoteStopCommandRequest> {

    @Override
    public RemoteStopCommandRequest decode(ByteBuf bodyBuffer) {
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        String pileCode = BCDUtil.bcdBytesToString(pileCodeBytes);

        byte gunNo = bodyBuffer.readByte();

        return new RemoteStopCommandRequest(pileCode, gunNo);
    }

    @Override
    public ByteBuf encode(RemoteStopCommandRequest msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeByte(BCDUtil.intToBcdByte(msg.getGunNo()));
        return buffer;
    }
}
