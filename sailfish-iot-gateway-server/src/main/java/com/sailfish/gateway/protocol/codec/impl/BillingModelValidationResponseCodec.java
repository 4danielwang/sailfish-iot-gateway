package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream_ack.BillingModelValidationResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x06, direction = MessageDirection.DOWNSTREAM_REPLY)
public class BillingModelValidationResponseCodec implements IMessageBodyCodec<BillingModelValidationResponse> {
    @Override
    public BillingModelValidationResponse decode(ByteBuf bodyBuffer) {
        BillingModelValidationResponse response = new BillingModelValidationResponse();
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        response.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        byte[] modelNoBytes = new byte[2];
        bodyBuffer.readBytes(modelNoBytes);
        response.setBillingModelNo(BCDUtil.bcdBytesToString(modelNoBytes));
        response.setValidationResult(bodyBuffer.readByte());
        return response;
    }

    @Override
    public ByteBuf encode(BillingModelValidationResponse dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getBillingModelNo(), 2));
        buffer.writeByte(dto.getValidationResult());
        return buffer;
    }
}
