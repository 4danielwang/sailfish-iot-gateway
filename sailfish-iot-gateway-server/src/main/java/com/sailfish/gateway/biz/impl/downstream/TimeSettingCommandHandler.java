package com.sailfish.gateway.biz.impl.downstream;

import com.sailfish.gateway.biz.IDownstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.common.enums.MessageDirection;
import com.sailfish.gateway.protocol.dto.downstream.TimeSetting;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.session.Session;
import io.netty.channel.ChannelFuture;
import org.springframework.stereotype.Component;

import static com.sailfish.gateway.common.Constants.FrameType.TIME_SYNC_CMD;

@Component
@CommandHandler(frameType = TIME_SYNC_CMD, direction = MessageDirection.DOWNSTREAM)
public class TimeSettingCommandHandler implements IDownstreamCommandHandler<TimeSetting> {
    @Override
    public ChannelFuture handle(Session session, short sequenceId, TimeSetting request) {
        YunChargeMessage<TimeSetting> message = new YunChargeMessage<TimeSetting>()
                .setSequenceNumber(sequenceId)
                .setFrameType(TIME_SYNC_CMD)
                .setBody(request);
        return session.getChannel().writeAndFlush(message);
    }
}
