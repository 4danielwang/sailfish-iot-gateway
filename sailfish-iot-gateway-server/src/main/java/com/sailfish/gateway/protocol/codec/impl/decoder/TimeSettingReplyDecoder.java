package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.common.utils.CP56Time2aUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.TimeSettingReply;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
@MessageCodec(frameType = 0x55)
public class TimeSettingReplyDecoder implements IMessageDecoder<TimeSettingReply> {
    @Override
    public TimeSettingReply decode(ByteBuf bodyBuffer) {
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        byte[] timeBytes = new byte[7];
        bodyBuffer.readBytes(timeBytes);

        // 第二步：创建对象并设置属性（数据格式转换）
        TimeSettingReply reply = new TimeSettingReply();
        reply.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        reply.setCurrentTime(CP56Time2aUtil.decode(timeBytes));

        return reply;
    }
}
