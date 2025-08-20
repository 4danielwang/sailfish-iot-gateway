package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.HeartbeatRequest;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x03)
public class HeartbeatRequestDecoder implements IMessageDecoder<HeartbeatRequest> {
    @Override
    public HeartbeatRequest decode(ByteBuf bodyBuffer) {
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        byte[] gunNoBytes = new byte[1];
        bodyBuffer.readBytes(gunNoBytes);
        int gunStatus = bodyBuffer.readUnsignedByte();

        // 第二步：创建对象并设置属性（数据格式转换）
        HeartbeatRequest request = new HeartbeatRequest();
        request.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        request.setGunNo(Integer.parseInt(BCDUtil.bcdBytesToString(gunNoBytes)));
        request.setGunStatus(gunStatus);
        
        return request;
    }
}
