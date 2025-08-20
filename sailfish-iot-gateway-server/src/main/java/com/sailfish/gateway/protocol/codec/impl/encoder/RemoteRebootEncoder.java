package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.RemoteReboot;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = (byte) 0x92)
public class RemoteRebootEncoder implements IMessageEncoder<RemoteReboot> {
    @Override
    public ByteBuf encode(RemoteReboot dto) {
        // 创建缓冲区
        ByteBuf buffer = Unpooled.buffer();

        // 第一步：准备所有需要写入的数据
        byte[] pileCodeBytes = BCDUtil.stringToBcdBytes(dto.getPileCode(), 7);
        int executeControl = dto.getExecuteControl();

        // 第二步：按照协议顺序写入数据
        buffer.writeBytes(pileCodeBytes);
        buffer.writeByte(executeControl);

        return buffer;
    }
}
