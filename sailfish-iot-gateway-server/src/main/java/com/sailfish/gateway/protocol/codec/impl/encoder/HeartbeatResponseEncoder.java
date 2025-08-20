package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.HeartbeatResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x04)
public class HeartbeatResponseEncoder implements IMessageEncoder<HeartbeatResponse> {

    @Override
    public ByteBuf encode(HeartbeatResponse dto) {
        // 创建缓冲区
        ByteBuf buffer = Unpooled.buffer();

        // 第一步：准备所有需要写入的数据
        byte[] pileCodeBytes = BCDUtil.stringToBcdBytes(dto.getPileCode(), 7);
        byte[] gunNoBytes = BCDUtil.stringToBcdBytes(String.valueOf(dto.getGunNo()), 1);
        int heartbeatAck = dto.getHeartbeatAck();

        // 第二步：按照协议顺序写入数据
        // 写入桩编码（BCD码，7字节）
        buffer.writeBytes(pileCodeBytes);
        // 写入枪号（BCD码，1字节）
        buffer.writeBytes(gunNoBytes);
        // 写入心跳应答（1字节）
        buffer.writeByte(heartbeatAck);

        return buffer;
    }
}
