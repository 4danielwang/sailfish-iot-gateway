package com.sailfish.gateway.protocol.codec.impl.encoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.common.utils.CP56Time2aUtil;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.dto.downstream.TimeSetting;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

@Component
@MessageCodec(frameType = 0x56)
public class TimeSettingEncoder implements IMessageEncoder<TimeSetting> {

    @Override
    public ByteBuf encode(TimeSetting dto) {
        // 创建缓冲区
        ByteBuf buffer = Unpooled.buffer();

        // 第一步：准备所有需要写入的数据
        byte[] pileCodeBytes = BCDUtil.stringToBcdBytes(dto.getPileCode(), 7);
        byte[] timeBytes = CP56Time2aUtil.encode(dto.getCurrentTime());

        // 第二步：按照协议顺序写入数据
        buffer.writeBytes(pileCodeBytes);
        buffer.writeBytes(timeBytes);

        return buffer;
    }
}
