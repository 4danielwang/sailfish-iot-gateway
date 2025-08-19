package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.LoginAuthRequest;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

@Component
@MessageCodec(frameType = 0x01)
public class LoginAuthRequestDecoder implements IMessageDecoder<LoginAuthRequest> {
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
}
