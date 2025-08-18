package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.downstream_ack.LoginAuthResponse;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;
import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x02, direction = MessageDirection.DOWNSTREAM_REPLY)
public class LoginAuthResponseCodec implements IMessageBodyCodec<LoginAuthResponse> {
    @Override
    public LoginAuthResponse decode(ByteBuf bodyBuffer) {
        LoginAuthResponse response = new LoginAuthResponse();

        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        response.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));

        response.setResult(bodyBuffer.readByte());
        return response;
    }

    @Override
    public ByteBuf encode(LoginAuthResponse dto) {
        ByteBuf buffer = Unpooled.buffer();
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        buffer.writeByte(dto.getResult());
        return buffer;
    }
}
