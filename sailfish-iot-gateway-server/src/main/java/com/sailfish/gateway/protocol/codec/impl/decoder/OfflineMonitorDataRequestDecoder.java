package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.OfflineMonitorDataRequest;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@MessageCodec(frameType = 0x13)
public class OfflineMonitorDataRequestDecoder implements IMessageDecoder<OfflineMonitorDataRequest> {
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

}
