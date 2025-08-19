package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.BillingModelValidationRequest;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x05)
public class BillingModelValidationRequestDecoder implements IMessageDecoder<BillingModelValidationRequest> {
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
}
