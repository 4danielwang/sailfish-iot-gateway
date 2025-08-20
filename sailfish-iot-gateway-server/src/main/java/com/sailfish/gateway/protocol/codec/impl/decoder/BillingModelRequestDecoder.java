package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.BillingModelRequest;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x09)
public class BillingModelRequestDecoder implements IMessageDecoder<BillingModelRequest> {
    @Override
    public BillingModelRequest decode(ByteBuf bodyBuffer) {
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);

        // 第二步：创建对象并设置属性（数据格式转换）
        BillingModelRequest request = new BillingModelRequest();
        request.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        return request;
    }
}
