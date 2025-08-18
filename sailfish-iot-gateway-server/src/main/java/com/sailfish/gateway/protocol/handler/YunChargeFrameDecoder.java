package com.sailfish.gateway.protocol.handler;

import com.sailfish.gateway.common.Constants;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
import org.springframework.stereotype.Component;

public class YunChargeFrameDecoder extends LengthFieldBasedFrameDecoder {

    public YunChargeFrameDecoder() {
        super(
            Constants.Protocol.MAX_FRAME_LENGTH,
            Constants.Protocol.LENGTH_FIELD_OFFSET,
            Constants.Protocol.LENGTH_FIELD_LENGTH,
            Constants.Protocol.LENGTH_ADJUSTMENT,
            Constants.Protocol.INITIAL_BYTES_TO_STRIP
        );
    }
}
