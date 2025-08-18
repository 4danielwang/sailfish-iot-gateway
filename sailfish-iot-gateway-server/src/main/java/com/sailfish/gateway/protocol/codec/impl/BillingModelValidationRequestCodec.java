package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.upstream.BillingModelValidationRequest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x05, direction = MessageDirection.UPSTREAM)
public class BillingModelValidationRequestCodec implements IMessageBodyCodec<BillingModelValidationRequest> {
    @Override
    public BillingModelValidationRequest decode(ByteBuf bodyBuffer) {
        BillingModelValidationRequest request = new BillingModelValidationRequest();
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        request.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        byte[] modelNoBytes = new byte[2];
        bodyBuffer.readBytes(modelNoBytes);
        request.setBillingModelNo(BCDUtil.bcdBytesToString(modelNoBytes));
        return request;
    }

    @Override
    public ByteBuf encode(BillingModelValidationRequest dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getBillingModelNo(), 2));
        return buffer;
    }
}
