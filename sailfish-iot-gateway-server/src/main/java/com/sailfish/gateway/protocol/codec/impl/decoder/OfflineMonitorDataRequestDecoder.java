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
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] transactionNoBytes = new byte[16];
        bodyBuffer.readBytes(transactionNoBytes);
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        byte[] gunNoBytes = new byte[1];
        bodyBuffer.readBytes(gunNoBytes);
        int status = bodyBuffer.readUnsignedByte();
        int gunIsInPlace = bodyBuffer.readUnsignedByte();
        int gunIsPlugged = bodyBuffer.readUnsignedByte();
        int outputVoltageRaw = bodyBuffer.readUnsignedShort();
        int outputCurrentRaw = bodyBuffer.readUnsignedShort();
        int gunTemperatureRaw = bodyBuffer.readUnsignedByte();
        long gunCode = bodyBuffer.readLong();
        int soc = bodyBuffer.readUnsignedByte();
        int batteryMaxTemperatureRaw = bodyBuffer.readUnsignedByte();
        int chargingTime = bodyBuffer.readUnsignedShort();
        int remainingTime = bodyBuffer.readUnsignedShort();
        long chargingEnergyRaw = bodyBuffer.readUnsignedInt();
        long lossChargingEnergyRaw = bodyBuffer.readUnsignedInt();
        long chargedAmountRaw = bodyBuffer.readUnsignedInt();
        int hardwareFault = bodyBuffer.readUnsignedShort();

        // 第二步：创建对象并设置属性（数据格式转换）
        OfflineMonitorDataRequest request = new OfflineMonitorDataRequest();
        request.setTransactionNo(BCDUtil.bcdBytesToString(transactionNoBytes));
        request.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        request.setGunNo(Integer.parseInt(BCDUtil.bcdBytesToString(gunNoBytes)));
        request.setStatus(status);
        request.setGunIsInPlace(gunIsInPlace);
        request.setGunIsPlugged(gunIsPlugged);
        request.setOutputVoltage(BigDecimal.valueOf(outputVoltageRaw).divide(BigDecimal.TEN));
        request.setOutputCurrent(BigDecimal.valueOf(outputCurrentRaw).divide(BigDecimal.TEN));
        request.setGunTemperature(gunTemperatureRaw - 50);
        request.setGunCode(String.valueOf(gunCode));
        request.setSoc(soc);
        request.setBatteryMaxTemperature(batteryMaxTemperatureRaw - 50);
        request.setChargingTime(chargingTime);
        request.setRemainingTime(remainingTime);
        request.setChargingEnergy(BigDecimal.valueOf(chargingEnergyRaw).divide(BigDecimal.valueOf(10000)));
        request.setLossChargingEnergy(BigDecimal.valueOf(lossChargingEnergyRaw).divide(BigDecimal.valueOf(10000)));
        request.setChargedAmount(BigDecimal.valueOf(chargedAmountRaw).divide(BigDecimal.valueOf(10000)));
        request.setHardwareFault(hardwareFault);

        return request;
    }

}
