package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.RemoteRebootReply;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = (byte) 0x91)
public class RemoteRebootReplyDecoder implements IMessageDecoder<RemoteRebootReply> {
    @Override
    public RemoteRebootReply decode(ByteBuf bodyBuffer) {
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        int settingResult = bodyBuffer.readUnsignedByte();

        // 第二步：创建对象并设置属性（数据格式转换）
        RemoteRebootReply reply = new RemoteRebootReply();
        reply.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        reply.setSettingResult(settingResult);

        return reply;
    }
}
