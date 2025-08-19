package com.sailfish.gateway.biz.impl.downstream;

import com.sailfish.gateway.biz.IDownstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.common.enums.MessageDirection;
import com.sailfish.gateway.protocol.dto.downstream.RemoteStartCommand;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.session.Session;
import io.netty.channel.ChannelFuture;
import org.springframework.stereotype.Component;

import static com.sailfish.gateway.common.Constants.FrameType.REMOTE_START_CMD;

@Component
@CommandHandler(frameType = REMOTE_START_CMD, direction = MessageDirection.DOWNSTREAM)
public class RemoteStartCommandHandler implements IDownstreamCommandHandler<RemoteStartCommand> {
    @Override
    public ChannelFuture handle(Session session, short sequenceId, RemoteStartCommand request) {
        YunChargeMessage<RemoteStartCommand> message = new YunChargeMessage<RemoteStartCommand>()
                .setSequenceNumber(sequenceId)
                .setFrameType(REMOTE_START_CMD)
                .setBody(request);
        return session.getChannel().writeAndFlush(message);
    }
}
