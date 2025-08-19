package com.sailfish.gateway.biz.impl.downstream;

import com.sailfish.gateway.biz.IDownstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.common.enums.MessageDirection;
import com.sailfish.gateway.protocol.dto.downstream.RemoteUpdate;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.session.Session;
import io.netty.channel.ChannelFuture;
import org.springframework.stereotype.Component;

import static com.sailfish.gateway.common.Constants.FrameType.REMOTE_UPDATE_CMD;

@Component
@CommandHandler(frameType = REMOTE_UPDATE_CMD, direction = MessageDirection.DOWNSTREAM)
public class RemoteUpdateCommandHandler implements IDownstreamCommandHandler<RemoteUpdate> {
    @Override
    public ChannelFuture handle(Session session, short sequenceId, RemoteUpdate request) {
        YunChargeMessage<RemoteUpdate> message = new YunChargeMessage<RemoteUpdate>()
                .setSequenceNumber(sequenceId)
                .setFrameType(REMOTE_UPDATE_CMD)
                .setBody(request);
        return session.getChannel().writeAndFlush(message);
    }
}
