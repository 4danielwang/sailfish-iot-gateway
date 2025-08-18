package com.sailfish.gateway.protocol.codec.impl;

import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageBodyCodec;
import com.sailfish.gateway.protocol.dto.upstream.LoginAuthRequest;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

@Component
@YunChargeCommand(frameType = 0x01, direction = MessageDirection.UPSTREAM)
public class LoginAuthRequestCodec implements IMessageBodyCodec<LoginAuthRequest> {
    @Override
    public LoginAuthRequest decode(ByteBuf bodyBuffer) {
        LoginAuthRequest request = new LoginAuthRequest();

        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        request.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));

        request.setPileType(bodyBuffer.readByte());
        request.setGunNumber(bodyBuffer.readByte());
        request.setProtocolVersion(bodyBuffer.readByte());

        byte[] programVersionBytes = new byte[8];
        bodyBuffer.readBytes(programVersionBytes);
        request.setProgramVersion(new String(programVersionBytes, StandardCharsets.US_ASCII).trim());

        request.setNetworkLinkType(bodyBuffer.readByte());

        byte[] simCardNumberBytes = new byte[10];
        bodyBuffer.readBytes(simCardNumberBytes);
        request.setSimCardNumber(BCDUtil.bcdBytesToString(simCardNumberBytes));

        request.setOperatorType(bodyBuffer.readByte());

        return request;
    }

    @Override
    public ByteBuf encode(LoginAuthRequest dto) {
        ByteBuf buffer = Unpooled.buffer();

        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getPileCode(), 7));
        buffer.writeByte(dto.getPileType());
        buffer.writeByte(dto.getGunNumber());
        buffer.writeByte(dto.getProtocolVersion());

        byte[] programVersionBytes = new byte[8];
        byte[] dtoProgramVersionBytes = dto.getProgramVersion().getBytes(StandardCharsets.US_ASCII);
        System.arraycopy(dtoProgramVersionBytes, 0, programVersionBytes, 0, Math.min(dtoProgramVersionBytes.length, 8));
        buffer.writeBytes(programVersionBytes);

        buffer.writeByte(dto.getNetworkLinkType());
        buffer.writeBytes(BCDUtil.stringToBcdBytes(dto.getSimCardNumber(), 10));
        buffer.writeByte(dto.getOperatorType());

        return buffer;
    }
}
