package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.common.utils.CP56Time2aUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.upstream_ack.TimeSettingReply;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x55, direction = MessageDirection.UPSTREAM_REPLY)
public class TimeSettingReplyCodec implements IMessageBodyCodec<TimeSettingReply> {
    @Override
    public TimeSettingReply decode(ByteBuf bodyBuffer) {
        String pileCode = BCDUtil.bcdBytesToString(readBytes(bodyBuffer, 7));
        LocalDateTime currentTime = CP56Time2aUtil.decode(readBytes(bodyBuffer, 7));
        return new TimeSettingReply(pileCode, currentTime);
    }

    @Override
    public ByteBuf encode(TimeSettingReply msg) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(msg.getPileCode(), 7));
        buffer.writeBytes(CP56Time2aUtil.encode(msg.getCurrentTime()));
        return buffer;
    }

    private byte[] readBytes(ByteBuf buffer, int length) {
        byte[] bytes = new byte[length];
        buffer.readBytes(bytes);
        return bytes;
    }
}
