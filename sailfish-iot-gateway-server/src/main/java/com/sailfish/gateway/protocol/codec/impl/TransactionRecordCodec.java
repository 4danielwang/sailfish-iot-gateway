package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.common.utils.CP56Time2aUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.upstream.TransactionRecord;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x3B, direction = MessageDirection.UPSTREAM)
public class TransactionRecordCodec implements IMessageBodyCodec<TransactionRecord> {
    @Override
    public TransactionRecord decode(ByteBuf bodyBuffer) {
        // ... (省略具体实现)
        return new TransactionRecord();
    }

    @Override
    public ByteBuf encode(TransactionRecord dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getTransactionNo(), 16));
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        buffer.writeByte(dto.getGunNo());
        buffer.writeBytes(CP56Time2aUtil.encode(dto.getStartTime()));
        buffer.writeBytes(CP56Time2aUtil.encode(dto.getEndTime()));
        buffer.writeInt(dto.getTipPrice().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getTipEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getLossTipEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getTipAmount().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getPeakPrice().multiply(BigDecimal.valueOf(100000)).intValue());
        buffer.writeInt(dto.getPeakEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getLossPeakEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getPeakAmount().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getFlatPrice().multiply(BigDecimal.valueOf(100000)).intValue());
        buffer.writeInt(dto.getFlatEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getLossFlatEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getFlatAmount().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getValleyPrice().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getValleyEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getLossValleyEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getValleyAmount().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getStartMeterReading().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getEndMeterReading().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getTotalEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getLossTotalEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getTotalAmount().multiply(BigDecimal.valueOf(10000)).intValue());

        byte[] vinBytes = new byte[17];
        byte[] dtoVinBytes = dto.getVin().getBytes(StandardCharsets.US_ASCII);
        System.arraycopy(dtoVinBytes, 0, vinBytes, 0, Math.min(dtoVinBytes.length, 17));
        buffer.writeBytes(vinBytes);

        buffer.writeByte(dto.getTransactionFlag());
        buffer.writeBytes(CP56Time2aUtil.encode(dto.getTransactionTime()));
        buffer.writeByte(dto.getStopReason());
        buffer.writeLong(dto.getPhysicalCardNo());

        return buffer;
    }
}
