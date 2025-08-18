package com.sailfish.gateway.bootstrap;

import com.sailfish.gateway.common.Constants;
import com.sailfish.gateway.protocol.handler.IdleEventHandler;
import com.sailfish.gateway.protocol.handler.MaxConnectionLimitHandler;
import com.sailfish.gateway.protocol.handler.YunChargeFrameDecoder;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.timeout.IdleStateHandler;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

@Component
public class ServerChannelInitializer extends ChannelInitializer<SocketChannel> {

    private final MaxConnectionLimitHandler maxConnectionLimitHandler;
    private final IdleEventHandler idleEventHandler;

    public ServerChannelInitializer(MaxConnectionLimitHandler maxConnectionLimitHandler,
                                    IdleEventHandler idleEventHandler) {
        this.maxConnectionLimitHandler = maxConnectionLimitHandler;
        this.idleEventHandler = idleEventHandler;
    }

    @Override
    protected void initChannel(SocketChannel ch) throws Exception {
        ch.pipeline()
                .addLast(maxConnectionLimitHandler)
                .addLast(new IdleStateHandler(Constants.Session.DEFAULT_HEARTBEAT_TIMEOUT, 0, 0, TimeUnit.SECONDS))
                .addLast(idleEventHandler)
                .addLast(new YunChargeFrameDecoder());
    }
}
