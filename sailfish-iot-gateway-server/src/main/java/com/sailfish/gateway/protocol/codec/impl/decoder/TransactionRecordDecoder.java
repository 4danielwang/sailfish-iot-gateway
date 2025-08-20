package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.common.utils.CP56Time2aUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.TransactionRecord;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;

@Component
@MessageCodec(frameType = 0x3B)
public class TransactionRecordDecoder implements IMessageDecoder<TransactionRecord> {

    @Override
    public TransactionRecord decode(ByteBuf body) {
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] transactionNoBytes = new byte[16];
        body.readBytes(transactionNoBytes);
        byte[] pileCodeBytes = new byte[7];
        body.readBytes(pileCodeBytes);
        byte[] gunNoBytes = new byte[1];
        body.readBytes(gunNoBytes);
        byte[] startTimeBytes = new byte[7];
        body.readBytes(startTimeBytes);
        byte[] endTimeBytes = new byte[7];
        body.readBytes(endTimeBytes);
        long tipPriceRaw = body.readUnsignedInt();
        long tipEnergyRaw = body.readUnsignedInt();
        long lossTipEnergyRaw = body.readUnsignedInt();
        long tipAmountRaw = body.readUnsignedInt();
        long peakPriceRaw = body.readUnsignedInt();
        long peakEnergyRaw = body.readUnsignedInt();
        long lossPeakEnergyRaw = body.readUnsignedInt();
        long peakAmountRaw = body.readUnsignedInt();
        long flatPriceRaw = body.readUnsignedInt();
        long flatEnergyRaw = body.readUnsignedInt();
        long lossFlatEnergyRaw = body.readUnsignedInt();
        long flatAmountRaw = body.readUnsignedInt();
        long valleyPriceRaw = body.readUnsignedInt();
        long valleyEnergyRaw = body.readUnsignedInt();
        long lossValleyEnergyRaw = body.readUnsignedInt();
        long valleyAmountRaw = body.readUnsignedInt();
        long meterStartValueRaw = body.readUnsignedInt();
        long meterEndValueRaw = body.readUnsignedInt();
        long totalEnergyRaw = body.readUnsignedInt();
        long lossTotalEnergyRaw = body.readUnsignedInt();
        long totalAmountRaw = body.readUnsignedInt();
        byte[] vinCodeBytes = new byte[17];
        body.readBytes(vinCodeBytes);
        int transactionFlag = body.readUnsignedByte();
        byte[] transactionTimeBytes = new byte[7];
        body.readBytes(transactionTimeBytes);
        int stopReason = body.readUnsignedByte();
        long physicalCardNo = body.readLong();

        // 第二步：创建对象并设置属性（数据格式转换）
        TransactionRecord record = new TransactionRecord();
        record.setTransactionNo(BCDUtil.bcdBytesToString(transactionNoBytes));
        record.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        record.setGunNo(Integer.parseInt(BCDUtil.bcdBytesToString(gunNoBytes)));
        record.setStartTime(CP56Time2aUtil.decode(startTimeBytes));
        record.setEndTime(CP56Time2aUtil.decode(endTimeBytes));
        record.setTipPrice(BigDecimal.valueOf(tipPriceRaw).divide(BigDecimal.valueOf(10000)));
        record.setTipEnergy(BigDecimal.valueOf(tipEnergyRaw).divide(BigDecimal.valueOf(10000)));
        record.setLossTipEnergy(BigDecimal.valueOf(lossTipEnergyRaw).divide(BigDecimal.valueOf(10000)));
        record.setTipAmount(BigDecimal.valueOf(tipAmountRaw).divide(BigDecimal.valueOf(10000)));
        record.setPeakPrice(BigDecimal.valueOf(peakPriceRaw).divide(BigDecimal.valueOf(100000)));
        record.setPeakEnergy(BigDecimal.valueOf(peakEnergyRaw).divide(BigDecimal.valueOf(10000)));
        record.setLossPeakEnergy(BigDecimal.valueOf(lossPeakEnergyRaw).divide(BigDecimal.valueOf(10000)));
        record.setPeakAmount(BigDecimal.valueOf(peakAmountRaw).divide(BigDecimal.valueOf(10000)));
        record.setFlatPrice(BigDecimal.valueOf(flatPriceRaw).divide(BigDecimal.valueOf(100000)));
        record.setFlatEnergy(BigDecimal.valueOf(flatEnergyRaw).divide(BigDecimal.valueOf(10000)));
        record.setLossFlatEnergy(BigDecimal.valueOf(lossFlatEnergyRaw).divide(BigDecimal.valueOf(10000)));
        record.setFlatAmount(BigDecimal.valueOf(flatAmountRaw).divide(BigDecimal.valueOf(10000)));
        record.setValleyPrice(BigDecimal.valueOf(valleyPriceRaw).divide(BigDecimal.valueOf(10000)));
        record.setValleyEnergy(BigDecimal.valueOf(valleyEnergyRaw).divide(BigDecimal.valueOf(10000)));
        record.setLossValleyEnergy(BigDecimal.valueOf(lossValleyEnergyRaw).divide(BigDecimal.valueOf(10000)));
        record.setValleyAmount(BigDecimal.valueOf(valleyAmountRaw).divide(BigDecimal.valueOf(10000)));
        record.setMeterStartValue(BigDecimal.valueOf(meterStartValueRaw).divide(BigDecimal.valueOf(10000)));
        record.setMeterEndValue(BigDecimal.valueOf(meterEndValueRaw).divide(BigDecimal.valueOf(10000)));
        record.setTotalEnergy(BigDecimal.valueOf(totalEnergyRaw).divide(BigDecimal.valueOf(10000)));
        record.setLossTotalEnergy(BigDecimal.valueOf(lossTotalEnergyRaw).divide(BigDecimal.valueOf(10000)));
        record.setTotalAmount(BigDecimal.valueOf(totalAmountRaw).divide(BigDecimal.valueOf(10000)));
        record.setVinCode(new String(vinCodeBytes, StandardCharsets.US_ASCII).trim());
        record.setTransactionFlag(transactionFlag);
        record.setTransactionTime(CP56Time2aUtil.decode(transactionTimeBytes));
        record.setStopReason(stopReason);
        record.setPhysicalCardNo(String.valueOf(physicalCardNo));

        return record;
    }
}
