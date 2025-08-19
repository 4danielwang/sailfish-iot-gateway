package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.upstream_ack.BillingModelResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@MessageCodec(frameType = 0x0A)
public class BillingModelResponseEncoder implements IMessageEncoder<BillingModelResponse> {
    @Override
    public ByteBuf encode(BillingModelResponse dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getBillingModelNo(), 2));
        buffer.writeInt(dto.getTipElectricityRate().multiply(BigDecimal.valueOf(100000)).intValue());
        buffer.writeInt(dto.getTipServiceRate().multiply(BigDecimal.valueOf(100000)).intValue());
        buffer.writeInt(dto.getPeakElectricityRate().multiply(BigDecimal.valueOf(100000)).intValue());
        buffer.writeInt(dto.getPeakServiceRate().multiply(BigDecimal.valueOf(100000)).intValue());
        buffer.writeInt(dto.getFlatElectricityRate().multiply(BigDecimal.valueOf(100000)).intValue());
        buffer.writeInt(dto.getFlatServiceRate().multiply(BigDecimal.valueOf(100000)).intValue());
        buffer.writeInt(dto.getValleyElectricityRate().multiply(BigDecimal.valueOf(100000)).intValue());
        buffer.writeInt(dto.getValleyServiceRate().multiply(BigDecimal.valueOf(100000)).intValue());
        buffer.writeByte(dto.getLossRatio());
        for (Byte rate : dto.getTimeSlotRates()) {
            buffer.writeByte(rate);
        }
        return buffer;
    }
}
