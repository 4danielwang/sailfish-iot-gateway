package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.RemoteStopCommandReply;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x35)
public class RemoteStopCommandReplyDecoder implements IMessageDecoder<RemoteStopCommandReply> {
    @Override
    public RemoteStopCommandReply decode(ByteBuf bodyBuffer) {
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        byte[] gunNoBytes = new byte[1];
        bodyBuffer.readBytes(gunNoBytes);
        byte[] stopResultBytes = new byte[1];
        bodyBuffer.readBytes(stopResultBytes);
        int failureReason = bodyBuffer.readUnsignedByte();

        // 第二步：创建对象并设置属性（数据格式转换）
        RemoteStopCommandReply reply = new RemoteStopCommandReply();
        reply.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        reply.setGunNo(Integer.parseInt(BCDUtil.bcdBytesToString(gunNoBytes)));
        reply.setStopResult(Integer.parseInt(BCDUtil.bcdBytesToString(stopResultBytes)));
        reply.setFailureReason(failureReason);

        return reply;
    }
}
