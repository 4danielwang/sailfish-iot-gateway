package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream.RemoteReboot;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;
import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = (byte) 0x92, direction = MessageDirection.DOWNSTREAM)
public class RemoteRebootCodec implements IMessageBodyCodec<RemoteReboot> {

    @Override
    public RemoteReboot decode(ByteBuf bodyBuffer) {
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        String pileCode = BCDUtil.bcdBytesToString(pileCodeBytes);

        byte control = bodyBuffer.readByte();

        return new RemoteReboot(pileCode, control);
    }

    @Override
    public ByteBuf encode(RemoteReboot msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeByte(msg.getControl());
        return buffer;
    }
}
