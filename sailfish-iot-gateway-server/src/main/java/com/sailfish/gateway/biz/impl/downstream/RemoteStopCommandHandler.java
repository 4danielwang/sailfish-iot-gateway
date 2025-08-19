package com.sailfish.gateway.biz.impl.downstream;

import com.sailfish.gateway.biz.IDownstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.common.enums.MessageDirection;
import com.sailfish.gateway.protocol.dto.downstream.RemoteStopCommandRequest;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.session.Session;
import io.netty.channel.ChannelFuture;
import org.springframework.stereotype.Component;

import static com.sailfish.gateway.common.Constants.FrameType.REMOTE_STOP_CMD;

@Component
@CommandHandler(frameType = REMOTE_STOP_CMD, direction = MessageDirection.DOWNSTREAM)
public class RemoteStopCommandHandler implements IDownstreamCommandHandler<RemoteStopCommandRequest> {
    @Override
    public ChannelFuture handle(Session session, short sequenceId, RemoteStopCommandRequest request) {
        YunChargeMessage<RemoteStopCommandRequest> message = new YunChargeMessage<RemoteStopCommandRequest>()
                .setSequenceNumber(sequenceId)
                .setFrameType(REMOTE_STOP_CMD)
                .setBody(request);
        return session.getChannel().writeAndFlush(message);
    }
}
