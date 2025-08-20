package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.LoginAuthResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

/**
 * 登录认证应答编码器
 * 用于将登录认证应答对象编码为二进制数据发送给设备
 * 
 * @author wangpeixin
 */
@Component
@MessageCodec(frameType = 0x02)
public class LoginAuthResponseEncoder implements IMessageEncoder<LoginAuthResponse> {
    @Override
    public ByteBuf encode(LoginAuthResponse dto) {
        // 创建缓冲区
        ByteBuf buffer = Unpooled.buffer();
        
        // 第一步：准备所有需要写入的数据
        byte[] pileCodeBytes = BCDUtil.stringToBcdBytes(dto.getPileCode(), 7);
        int result = dto.getResult();
        
        // 第二步：按照协议顺序写入数据
        // 写入桩编码（BCD码，7字节）
        buffer.writeBytes(pileCodeBytes);
        
        // 写入登录结果（1字节）- 0x00：登录成功 0x01：登录失败
        buffer.writeByte(result);
        
        return buffer;
    }
}
