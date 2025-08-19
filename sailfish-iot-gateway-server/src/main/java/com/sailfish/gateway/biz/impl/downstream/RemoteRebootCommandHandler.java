package com.sailfish.gateway.biz.impl.downstream;

import com.sailfish.gateway.biz.IDownstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.common.enums.MessageDirection;
import com.sailfish.gateway.protocol.dto.downstream.RemoteReboot;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.session.Session;
import io.netty.channel.ChannelFuture;
import org.springframework.stereotype.Component;

import static com.sailfish.gateway.common.Constants.FrameType.REMOTE_RESTART_CMD;

@Component
@CommandHandler(frameType = REMOTE_RESTART_CMD, direction = MessageDirection.DOWNSTREAM)
public class RemoteRebootCommandHandler implements IDownstreamCommandHandler<RemoteReboot> {
    @Override
    public ChannelFuture handle(Session session, short sequenceId, RemoteReboot request) {
        YunChargeMessage<RemoteReboot> message = new YunChargeMessage<RemoteReboot>()
                .setSequenceNumber(sequenceId)
                .setFrameType(REMOTE_RESTART_CMD)
                .setBody(request);
        return session.getChannel().writeAndFlush(message);
    }
}
