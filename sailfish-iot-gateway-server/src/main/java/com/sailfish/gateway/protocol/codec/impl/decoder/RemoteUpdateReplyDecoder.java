package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.RemoteUpdateReply;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = (byte) 0x93)
public class RemoteUpdateReplyDecoder implements IMessageDecoder<RemoteUpdateReply> {
    @Override
    public RemoteUpdateReply decode(ByteBuf bodyBuffer) {
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        int updateStatus = bodyBuffer.readUnsignedByte();

        // 第二步：创建对象并设置属性（数据格式转换）
        RemoteUpdateReply reply = new RemoteUpdateReply();
        reply.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        reply.setUpdateStatus(updateStatus);

        return reply;
    }
}
