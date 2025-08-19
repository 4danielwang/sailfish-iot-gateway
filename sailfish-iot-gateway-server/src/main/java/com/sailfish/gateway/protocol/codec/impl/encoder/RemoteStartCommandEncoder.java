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
