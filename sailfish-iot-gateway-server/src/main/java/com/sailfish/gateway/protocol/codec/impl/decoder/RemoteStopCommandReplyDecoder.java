package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.downstream_ack.RemoteStopCommandReply;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x35)
public class RemoteStopCommandReplyDecoder implements IMessageDecoder<RemoteStopCommandReply> {
    @Override
    public RemoteStopCommandReply decode(ByteBuf bodyBuffer) {
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        byte gunNo = bodyBuffer.readByte();
        byte stopResult = bodyBuffer.readByte();
        byte failReason = bodyBuffer.readByte();
        return new RemoteStopCommandReply(pileCode, gunNo, stopResult, failReason);
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
