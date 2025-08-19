package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.BillingModelSetting;
import com.sailfish.gateway.common.utils.BCDUtil;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@MessageCodec(frameType = 0x58)
public class BillingModelSettingEncoder implements IMessageEncoder<BillingModelSetting> {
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
