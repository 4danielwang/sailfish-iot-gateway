package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.downstream_ack.RemoteStartCommandReply;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x33)
public class RemoteStartCommandReplyDecoder implements IMessageDecoder<RemoteStartCommandReply> {
    @Override
    public RemoteStartCommandReply decode(ByteBuf bodyBuffer) {
        String transactionNo = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 16));
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        byte gunNo = bodyBuffer.readByte();
        byte startResult = bodyBuffer.readByte();
        byte failReason = bodyBuffer.readByte();
        return new RemoteStartCommandReply(transactionNo, pileCode, gunNo, startResult, failReason);
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
