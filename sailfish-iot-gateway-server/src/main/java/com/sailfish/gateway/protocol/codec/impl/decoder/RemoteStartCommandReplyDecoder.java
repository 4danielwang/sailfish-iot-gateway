package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.RemoteStartCommandReply;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x33)
public class RemoteStartCommandReplyDecoder implements IMessageDecoder<RemoteStartCommandReply> {
    @Override
    public RemoteStartCommandReply decode(ByteBuf bodyBuffer) {
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] transactionNoBytes = new byte[16];
        bodyBuffer.readBytes(transactionNoBytes);
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        byte[] gunNoBytes = new byte[1];
        bodyBuffer.readBytes(gunNoBytes);
        byte[] startResultBytes = new byte[1];
        bodyBuffer.readBytes(startResultBytes);
        int failureReason = bodyBuffer.readUnsignedByte();

        // 第二步：创建对象并设置属性（数据格式转换）
        RemoteStartCommandReply reply = new RemoteStartCommandReply();
        reply.setTransactionNo(BCDUtil.bcdBytesToString(transactionNoBytes));
        reply.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        reply.setGunNo(Integer.parseInt(BCDUtil.bcdBytesToString(gunNoBytes)));
        reply.setStartResult(Integer.parseInt(BCDUtil.bcdBytesToString(startResultBytes)));
        reply.setFailureReason(failureReason);

        return reply;
    }
}
