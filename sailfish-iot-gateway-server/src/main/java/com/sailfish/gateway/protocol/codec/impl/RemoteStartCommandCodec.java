package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream.RemoteStartCommand;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x34, direction = MessageDirection.DOWNSTREAM)
public class RemoteStartCommandCodec implements IMessageBodyCodec<RemoteStartCommand> {
    @Override
    public RemoteStartCommand decode(ByteBuf bodyBuffer) {
        String transactionNo = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 16));
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        byte gunNo = bodyBuffer.readByte();
        String logicalCardNo = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 8));
        long physicalCardNo = bodyBuffer.readLong();
        BigDecimal accountBalance = new BigDecimal(bodyBuffer.readInt()).divide(new BigDecimal(100));
        return new RemoteStartCommand(transactionNo, pileCode, gunNo, logicalCardNo, physicalCardNo, accountBalance);
    }

    @Override
    public ByteBuf encode(RemoteStartCommand msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getTransactionNo(), 16));
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeByte(BCDUtil.intToBcdByte(msg.getGunNo()));
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getLogicalCardNo(), 8));
        buffer.writeLong(msg.getPhysicalCardNo());
        buffer.writeInt(msg.getAccountBalance().multiply(new BigDecimal(100)).intValue());
        return buffer;
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
