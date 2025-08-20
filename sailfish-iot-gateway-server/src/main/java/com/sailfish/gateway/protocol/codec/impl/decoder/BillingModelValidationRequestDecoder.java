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
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        byte[] modelNoBytes = new byte[2];
        bodyBuffer.readBytes(modelNoBytes);

        // 第二步：创建对象并设置属性（数据格式转换）
        BillingModelValidationRequest request = new BillingModelValidationRequest();
        request.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        request.setBillingModelNo(BCDUtil.bcdBytesToString(modelNoBytes));
        return request;
    }
}
