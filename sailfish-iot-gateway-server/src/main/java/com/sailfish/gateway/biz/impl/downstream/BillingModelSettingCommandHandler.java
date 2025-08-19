package com.sailfish.gateway.biz.impl.downstream;

import com.sailfish.gateway.biz.IDownstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.common.enums.MessageDirection;
import com.sailfish.gateway.protocol.dto.downstream.BillingModelSetting;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.session.Session;
import io.netty.channel.ChannelFuture;
import org.springframework.stereotype.Component;

import static com.sailfish.gateway.common.Constants.FrameType.BILLING_MODEL_SET_CMD;

@Component
@CommandHandler(frameType = BILLING_MODEL_SET_CMD, direction = MessageDirection.DOWNSTREAM)
public class BillingModelSettingCommandHandler implements IDownstreamCommandHandler<BillingModelSetting> {
    @Override
    public ChannelFuture handle(Session session, short sequenceId, BillingModelSetting request) {
        YunChargeMessage<BillingModelSetting> message = new YunChargeMessage<BillingModelSetting>()
                .setSequenceNumber(sequenceId)
                .setFrameType(BILLING_MODEL_SET_CMD)
                .setBody(request);
        return session.getChannel().writeAndFlush(message);
    }
}
