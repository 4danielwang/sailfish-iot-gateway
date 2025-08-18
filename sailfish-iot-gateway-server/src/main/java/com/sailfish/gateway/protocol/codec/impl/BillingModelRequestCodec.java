package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.upstream.BillingModelRequest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x09)
public class BillingModelRequestCodec implements IMessageBodyCodec<BillingModelRequest> {
    @Override
    public BillingModelRequest decode(ByteBuf bodyBuffer) {
        BillingModelRequest request = new BillingModelRequest();
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        request.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        return request;
    }

    @Override
    public ByteBuf encode(BillingModelRequest dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        return buffer;
    }
}
