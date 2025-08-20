package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.BillingModelSettingReply;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x57)
public class BillingModelSettingReplyDecoder implements IMessageDecoder<BillingModelSettingReply> {
    @Override
    public BillingModelSettingReply decode(ByteBuf bodyBuffer) {
        // 第一步：从ByteBuf中读取所有原始数据
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        int settingResult = bodyBuffer.readUnsignedByte();

        // 第二步：创建对象并设置属性（数据格式转换）
        BillingModelSettingReply reply = new BillingModelSettingReply();
        reply.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        reply.setSettingResult(settingResult);

        return reply;
    }
}
