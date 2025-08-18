package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream_ack.BillingModelSettingReply;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x57)
public class BillingModelSettingReplyCodec implements IMessageBodyCodec<BillingModelSettingReply> {
    @Override
    public BillingModelSettingReply decode(ByteBuf bodyBuffer) {
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        byte result = bodyBuffer.readByte();
        return new BillingModelSettingReply(pileCode, result);
    }

    @Override
    public ByteBuf encode(BillingModelSettingReply msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeByte(msg.getResult());
        return buffer;
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
