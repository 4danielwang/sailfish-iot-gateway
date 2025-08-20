package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.TransactionRecordAckResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x40)
public class TransactionRecordAckResponseEncoder implements IMessageEncoder<TransactionRecordAckResponse> {

    @Override
    public ByteBuf encode(TransactionRecordAckResponse dto) {
        // 创建缓冲区
        ByteBuf buffer = Unpooled.buffer();

        // 第一步：准备所有需要写入的数据
        byte[] transactionNoBytes = BCDUtil.stringToBcdBytes(dto.getTransactionNo(), 16);
        int result = dto.getResult();

        // 第二步：按照协议顺序写入数据
        buffer.writeBytes(transactionNoBytes);
        buffer.writeByte(result);

        return buffer;
    }
}
