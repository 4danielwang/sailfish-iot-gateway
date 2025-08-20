package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.BillingModelValidationResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x06)
public class BillingModelValidationResponseEncoder implements IMessageEncoder<BillingModelValidationResponse> {
    @Override
    public ByteBuf encode(BillingModelValidationResponse dto) {
        // 创建缓冲区
        ByteBuf buffer = Unpooled.buffer();

        // 第一步：准备所有需要写入的数据
        byte[] pileCodeBytes = BCDUtil.stringToBcdBytes(dto.getPileCode(), 7);
        byte[] modelNoBytes = BCDUtil.stringToBcdBytes(dto.getBillingModelNo(), 2);
        int validationResult = dto.getValidationResult();

        // 第二步：按照协议顺序写入数据
        buffer.writeBytes(pileCodeBytes);
        buffer.writeBytes(modelNoBytes);
        buffer.writeByte(validationResult);

        return buffer;
    }
}
