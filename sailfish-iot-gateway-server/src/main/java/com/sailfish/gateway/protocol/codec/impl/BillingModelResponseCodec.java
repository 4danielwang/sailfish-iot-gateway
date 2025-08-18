package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream_ack.BillingModelResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x0A, direction = MessageDirection.DOWNSTREAM_REPLY)
public class BillingModelResponseCodec implements IMessageBodyCodec<BillingModelResponse> {
    @Override
    public BillingModelResponse decode(ByteBuf bodyBuffer) {
        BillingModelResponse response = new BillingModelResponse();
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        response.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        byte[] modelNoBytes = new byte[2];
        bodyBuffer.readBytes(modelNoBytes);
        response.setBillingModelNo(BCDUtil.bcdBytesToString(modelNoBytes));
        response.setTipElectricityRate(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(100000)));
        response.setTipServiceRate(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(100000)));
        response.setPeakElectricityRate(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(100000)));
        response.setPeakServiceRate(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(100000)));
        response.setFlatElectricityRate(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(100000)));
        response.setFlatServiceRate(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(100000)));
        response.setValleyElectricityRate(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(100000)));
        response.setValleyServiceRate(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(100000)));
        response.setLossRatio(bodyBuffer.readByte());
        List<Byte> timeSlotRates = new ArrayList<>(48);
        for (int i = 0; i < 48; i++) {
            timeSlotRates.add(bodyBuffer.readByte());
        }
        response.setTimeSlotRates(timeSlotRates);
        return response;
    }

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
