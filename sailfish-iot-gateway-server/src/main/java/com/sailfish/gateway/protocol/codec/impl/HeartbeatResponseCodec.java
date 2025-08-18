package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream_ack.HeartbeatResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x04, direction = MessageDirection.DOWNSTREAM_REPLY)
public class HeartbeatResponseCodec implements IMessageBodyCodec<HeartbeatResponse> {
    @Override
    public HeartbeatResponse decode(ByteBuf bodyBuffer) {
        HeartbeatResponse response = new HeartbeatResponse();
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        response.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        response.setGunNo(bodyBuffer.readByte());
        response.setHeartbeatAck(bodyBuffer.readByte());
        return response;
    }

    @Override
    public ByteBuf encode(HeartbeatResponse dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        buffer.writeByte(dto.getGunNo());
        buffer.writeByte(dto.getHeartbeatAck());
        return buffer;
    }
}
