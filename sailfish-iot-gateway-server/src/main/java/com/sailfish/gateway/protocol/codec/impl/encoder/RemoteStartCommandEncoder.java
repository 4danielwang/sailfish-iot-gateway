package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.RemoteStartCommand;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
@MessageCodec(frameType = 0x34)
public class RemoteStartCommandEncoder implements IMessageEncoder<RemoteStartCommand> {
    @Override
    public ByteBuf encode(RemoteStartCommand dto) {
        // 创建缓冲区
        ByteBuf buffer = Unpooled.buffer();

        // 第一步：准备所有需要写入的数据
        byte[] transactionNoBytes = BCDUtil.stringToBcdBytes(dto.getTransactionNo(), 16);
        byte[] pileCodeBytes = BCDUtil.stringToBcdBytes(dto.getPileCode(), 7);
        byte[] gunNoBytes = BCDUtil.stringToBcdBytes(String.valueOf(dto.getGunNo()), 1);
        byte[] logicalCardNoBytes = BCDUtil.stringToBcdBytes(dto.getLogicalCardNo(), 8);
        long physicalCardNo = Long.parseLong(dto.getPhysicalCardNo());
        int accountBalance = dto.getAccountBalance().multiply(new BigDecimal(100)).intValue();

        // 第二步：按照协议顺序写入数据
        buffer.writeBytes(transactionNoBytes);
        buffer.writeBytes(pileCodeBytes);
        buffer.writeBytes(gunNoBytes);
        buffer.writeBytes(logicalCardNoBytes);
        buffer.writeLong(physicalCardNo);
        buffer.writeInt(accountBalance);

        return buffer;
    }
}
