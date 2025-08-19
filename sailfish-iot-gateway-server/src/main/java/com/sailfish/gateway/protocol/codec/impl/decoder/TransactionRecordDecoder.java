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
        TransactionRecord record = new TransactionRecord();

        byte[] transactionNoBytes = new byte[16];
        body.readBytes(transactionNoBytes);
        record.setTransactionNo(BCDUtil.bcdBytesToString(transactionNoBytes));

        byte[] pileCodeBytes = new byte[7];
        body.readBytes(pileCodeBytes);
        record.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));

        record.setGunNo(body.readByte());

        byte[] startTimeBytes = new byte[7];
        body.readBytes(startTimeBytes);
        record.setStartTime(CP56Time2aUtil.decode(startTimeBytes));

        byte[] endTimeBytes = new byte[7];
        body.readBytes(endTimeBytes);
        record.setEndTime(CP56Time2aUtil.decode(endTimeBytes));

        record.setTipPrice(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setTipEnergy(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setLossTipEnergy(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setTipAmount(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));

        record.setPeakPrice(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(100000)));
        record.setPeakEnergy(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setLossPeakEnergy(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setPeakAmount(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));

        record.setFlatPrice(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(100000)));
        record.setFlatEnergy(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setLossFlatEnergy(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setFlatAmount(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));

        record.setValleyPrice(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setValleyEnergy(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setLossValleyEnergy(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setValleyAmount(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));

        record.setStartMeterReading(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setEndMeterReading(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setTotalEnergy(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setLossTotalEnergy(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));
        record.setTotalAmount(BigDecimal.valueOf(body.readInt()).divide(BigDecimal.valueOf(10000)));

        byte[] vinBytes = new byte[17];
        body.readBytes(vinBytes);
        record.setVin(new String(vinBytes, StandardCharsets.US_ASCII).trim());

        record.setTransactionFlag(body.readByte());

        byte[] transactionTimeBytes = new byte[7];
        body.readBytes(transactionTimeBytes);
        record.setTransactionTime(CP56Time2aUtil.decode(transactionTimeBytes));

        record.setStopReason(body.readByte());
        record.setPhysicalCardNo(body.readLong());

        return record;
    }
}
