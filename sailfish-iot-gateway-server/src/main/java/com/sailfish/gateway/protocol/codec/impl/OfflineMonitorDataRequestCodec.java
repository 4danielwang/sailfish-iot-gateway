package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.upstream.OfflineMonitorDataRequest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x13, direction = MessageDirection.UPSTREAM)
public class OfflineMonitorDataRequestCodec implements IMessageBodyCodec<OfflineMonitorDataRequest> {
    @Override
    public OfflineMonitorDataRequest decode(ByteBuf bodyBuffer) {
        OfflineMonitorDataRequest request = new OfflineMonitorDataRequest();
        byte[] transactionNoBytes = new byte[16];
        bodyBuffer.readBytes(transactionNoBytes);
        request.setTransactionNo(BCDUtil.bcdBytesToString(transactionNoBytes));
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        request.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        request.setGunNo(bodyBuffer.readByte());
        request.setStatus(bodyBuffer.readByte());
        request.setGunPosition(bodyBuffer.readByte());
        request.setGunPlug(bodyBuffer.readByte());
        request.setOutputVoltage(BigDecimal.valueOf(bodyBuffer.readShort()).divide(BigDecimal.TEN));
        request.setOutputCurrent(BigDecimal.valueOf(bodyBuffer.readShort()).divide(BigDecimal.TEN));
        request.setGunLineTemperature((byte) (bodyBuffer.readByte() - 50));
        request.setGunLineCode(bodyBuffer.readLong());
        request.setSoc(bodyBuffer.readByte());
        request.setBatteryMaxTemperature((byte) (bodyBuffer.readByte() - 50));
        request.setAccumulatedChargingTime(bodyBuffer.readShort());
        request.setRemainingTime(bodyBuffer.readShort());
        request.setChargedEnergy(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(10000)));
        request.setLossChargedEnergy(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(10000)));
        request.setChargedAmount(BigDecimal.valueOf(bodyBuffer.readInt()).divide(BigDecimal.valueOf(10000)));
        request.setHardwareFault(bodyBuffer.readShort());
        return request;
    }

    @Override
    public ByteBuf encode(OfflineMonitorDataRequest dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getTransactionNo(), 16));
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        buffer.writeByte(dto.getGunNo());
        buffer.writeByte(dto.getStatus());
        buffer.writeByte(dto.getGunPosition());
        buffer.writeByte(dto.getGunPlug());
        buffer.writeShort(dto.getOutputVoltage().multiply(BigDecimal.TEN).intValue());
        buffer.writeShort(dto.getOutputCurrent().multiply(BigDecimal.TEN).intValue());
        buffer.writeByte(dto.getGunLineTemperature() + 50);
        buffer.writeLong(dto.getGunLineCode());
        buffer.writeByte(dto.getSoc());
        buffer.writeByte(dto.getBatteryMaxTemperature() + 50);
        buffer.writeShort(dto.getAccumulatedChargingTime());
        buffer.writeShort(dto.getRemainingTime());
        buffer.writeInt(dto.getChargedEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getLossChargedEnergy().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeInt(dto.getChargedAmount().multiply(BigDecimal.valueOf(10000)).intValue());
        buffer.writeShort(dto.getHardwareFault());
        return buffer;
    }
}
