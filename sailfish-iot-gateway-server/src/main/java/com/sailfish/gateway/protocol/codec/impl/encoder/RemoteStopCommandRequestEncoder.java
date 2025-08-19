package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.RemoteStopCommandRequest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x36)
public class RemoteStopCommandRequestEncoder implements IMessageEncoder<RemoteStopCommandRequest> {

    @Override
    public ByteBuf encode(RemoteStopCommandRequest msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeByte(BCDUtil.intToBcdByte(msg.getGunNo()));
        return buffer;
    }
}
