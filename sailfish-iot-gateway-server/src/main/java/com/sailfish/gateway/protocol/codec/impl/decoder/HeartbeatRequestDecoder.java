package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.HeartbeatRequest;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x03)
public class HeartbeatRequestDecoder implements IMessageDecoder<HeartbeatRequest> {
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
}
