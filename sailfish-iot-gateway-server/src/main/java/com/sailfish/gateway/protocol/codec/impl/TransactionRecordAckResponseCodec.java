package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.upstream_ack.TransactionRecordAckResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x40)
public class TransactionRecordAckResponseCodec implements IMessageBodyCodec<TransactionRecordAckResponse> {
    @Override
    public TransactionRecordAckResponse decode(ByteBuf bodyBuffer) {
        TransactionRecordAckResponse response = new TransactionRecordAckResponse();
        byte[] transactionNoBytes = new byte[16];
        bodyBuffer.readBytes(transactionNoBytes);
        response.setTransactionNo(BCDUtil.bcdBytesToString(transactionNoBytes));
        response.setAckResult(bodyBuffer.readByte());
        return response;
    }

    @Override
    public ByteBuf encode(TransactionRecordAckResponse dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getTransactionNo(), 16));
        buffer.writeByte(dto.getAckResult());
        return buffer;
    }
}
