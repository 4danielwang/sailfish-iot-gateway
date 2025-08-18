package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream.BillingModelSetting;
import com.sailfish.gateway.common.utils.BCDUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x58, direction = MessageDirection.DOWNSTREAM)
public class BillingModelSettingCodec implements IMessageBodyCodec<BillingModelSetting> {
    @Override
    public BillingModelSetting decode(ByteBuf bodyBuffer) {
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        String billingModelNo = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 2));
        BigDecimal tipElectricityRate = new BigDecimal(bodyBuffer.readInt()).divide(new BigDecimal(100000));
        BigDecimal tipServiceRate = new BigDecimal(bodyBuffer.readInt()).divide(new BigDecimal(100000));
        BigDecimal peakElectricityRate = new BigDecimal(bodyBuffer.readInt()).divide(new BigDecimal(100000));
        BigDecimal peakServiceRate = new BigDecimal(bodyBuffer.readInt()).divide(new BigDecimal(100000));
        BigDecimal flatElectricityRate = new BigDecimal(bodyBuffer.readInt()).divide(new BigDecimal(100000));
        BigDecimal flatServiceRate = new BigDecimal(bodyBuffer.readInt()).divide(new BigDecimal(100000));
        BigDecimal valleyElectricityRate = new BigDecimal(bodyBuffer.readInt()).divide(new BigDecimal(100000));
        BigDecimal valleyServiceRate = new BigDecimal(bodyBuffer.readInt()).divide(new BigDecimal(100000));
        byte lossRatio = bodyBuffer.readByte();

        List<Byte> timeSlotRates = new ArrayList<>(48);
        for (int i = 0; i < 48; i++) {
            timeSlotRates.add(bodyBuffer.readByte());
        }

        return new BillingModelSetting(pileCode, billingModelNo, tipElectricityRate, tipServiceRate, peakElectricityRate, peakServiceRate, flatElectricityRate, flatServiceRate, valleyElectricityRate, valleyServiceRate, lossRatio, timeSlotRates);
    }

    @Override
    public ByteBuf encode(BillingModelSetting msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getBillingModelNo(), 2));
        buffer.writeInt(msg.getTipElectricityRate().multiply(new BigDecimal(100000)).intValue());
        buffer.writeInt(msg.getTipServiceRate().multiply(new BigDecimal(100000)).intValue());
        buffer.writeInt(msg.getPeakElectricityRate().multiply(new BigDecimal(100000)).intValue());
        buffer.writeInt(msg.getPeakServiceRate().multiply(new BigDecimal(100000)).intValue());
        buffer.writeInt(msg.getFlatElectricityRate().multiply(new BigDecimal(100000)).intValue());
        buffer.writeInt(msg.getFlatServiceRate().multiply(new BigDecimal(100000)).intValue());
        buffer.writeInt(msg.getValleyElectricityRate().multiply(new BigDecimal(100000)).intValue());
        buffer.writeInt(msg.getValleyServiceRate().multiply(new BigDecimal(100000)).intValue());
        buffer.writeByte(msg.getLossRatio());

        for (Byte rate : msg.getTimeSlotRates()) {
            buffer.writeByte(rate);
        }
        return buffer;
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
