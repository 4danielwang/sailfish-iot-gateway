package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.common.utils.CP56Time2aUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.downstream_ack.TimeSettingReply;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@MessageCodec(frameType = 0x55)
public class TimeSettingReplyDecoder implements IMessageDecoder<TimeSettingReply> {
    @Override
    public TimeSettingReply decode(ByteBuf bodyBuffer) {
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        LocalDateTime currentTime = CP56Time2aUtil.decode(readBytes(bodyBuffer, 7));
        return new TimeSettingReply(pileCode, currentTime);
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
