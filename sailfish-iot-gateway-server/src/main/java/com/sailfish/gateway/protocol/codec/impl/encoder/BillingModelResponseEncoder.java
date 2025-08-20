package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.BillingModelResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@MessageCodec(frameType = 0x0A)
public class BillingModelResponseEncoder implements IMessageEncoder<BillingModelResponse> {
    @Override
    public ByteBuf encode(BillingModelResponse dto) {
        // 创建缓冲区
        ByteBuf buffer = Unpooled.buffer();

        // 第一步：准备所有需要写入的数据
        byte[] pileCodeBytes = BCDUtil.stringToBcdBytes(dto.getPileCode(), 7);
        byte[] modelNoBytes = BCDUtil.stringToBcdBytes(dto.getBillingModelNo(), 2);
        int tipElectricityRate = dto.getTipElectricityRate().multiply(BigDecimal.valueOf(100000)).intValue();
        int tipServiceRate = dto.getTipServiceRate().multiply(BigDecimal.valueOf(100000)).intValue();
        int peakElectricityRate = dto.getPeakElectricityRate().multiply(BigDecimal.valueOf(100000)).intValue();
        int peakServiceRate = dto.getPeakServiceRate().multiply(BigDecimal.valueOf(100000)).intValue();
        int flatElectricityRate = dto.getFlatElectricityRate().multiply(BigDecimal.valueOf(100000)).intValue();
        int flatServiceRate = dto.getFlatServiceRate().multiply(BigDecimal.valueOf(100000)).intValue();
        int valleyElectricityRate = dto.getValleyElectricityRate().multiply(BigDecimal.valueOf(100000)).intValue();
        int valleyServiceRate = dto.getValleyServiceRate().multiply(BigDecimal.valueOf(100000)).intValue();
        int lossRatio = dto.getLossRatio();

        // 第二步：按照协议顺序写入数据
        buffer.writeBytes(pileCodeBytes);
        buffer.writeBytes(modelNoBytes);
        buffer.writeInt(tipElectricityRate);
        buffer.writeInt(tipServiceRate);
        buffer.writeInt(peakElectricityRate);
        buffer.writeInt(peakServiceRate);
        buffer.writeInt(flatElectricityRate);
        buffer.writeInt(flatServiceRate);
        buffer.writeInt(valleyElectricityRate);
        buffer.writeInt(valleyServiceRate);
        buffer.writeByte(lossRatio);
        for (Integer rate : dto.getTimeSlotRates()) {
            buffer.writeByte(rate);
        }
        return buffer;
    }
}
