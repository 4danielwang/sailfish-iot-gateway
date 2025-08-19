package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.downstream_ack.RemoteUpdateReply;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = (byte) 0x93)
public class RemoteUpdateReplyDecoder implements IMessageDecoder<RemoteUpdateReply> {
    @Override
    public RemoteUpdateReply decode(ByteBuf bodyBuffer) {
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        byte updateStatus = bodyBuffer.readByte();
        return new RemoteUpdateReply(pileCode, updateStatus);
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
