package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.upstream.HeartbeatRequest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x03, direction = MessageDirection.UPSTREAM)
public class HeartbeatRequestCodec implements IMessageBodyCodec<HeartbeatRequest> {
    @Override
    public HeartbeatRequest decode(ByteBuf bodyBuffer) {
        HeartbeatRequest request = new HeartbeatRequest();
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        request.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        request.setGunNo(bodyBuffer.readByte());
        request.setGunStatus(bodyBuffer.readByte());
        return request;
    }

    @Override
    public ByteBuf encode(HeartbeatRequest dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        buffer.writeByte(dto.getGunNo());
        buffer.writeByte(dto.getGunStatus());
        return buffer;
    }
}
