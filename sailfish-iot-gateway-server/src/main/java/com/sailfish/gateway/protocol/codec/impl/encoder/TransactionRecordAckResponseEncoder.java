package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.upstream_ack.TransactionRecordAckResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x40)
public class TransactionRecordAckResponseEncoder implements IMessageEncoder<TransactionRecordAckResponse> {

    @Override
    public ByteBuf encode(TransactionRecordAckResponse dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getTransactionNo(), 16));
        buffer.writeByte(dto.getAckResult());
        return buffer;
    }
}
