package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.upstream_ack.BillingModelValidationResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x06)
public class BillingModelValidationResponseEncoder implements IMessageEncoder<BillingModelValidationResponse> {
    @Override
    public ByteBuf encode(BillingModelValidationResponse dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getBillingModelNo(), 2));
        buffer.writeByte(dto.getValidationResult());
        return buffer;
    }
}
