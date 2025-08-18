package com.sailfish.gateway.bootstrap;

import com.sailfish.gateway.common.Constants;
import com.sailfish.gateway.protocol.handler.*;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.LengthFieldBasedFrameDecoder;
import io.netty.handler.timeout.IdleStateHandler;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;
import com.sailfish.gateway.config.GatewayProperties;

@Component
public class ServerChannelInitializer extends ChannelInitializer<SocketChannel> {
    private final GatewayProperties gatewayProperties;
    private final MaxConnectionLimitHandler maxConnectionLimitHandler;
    private final IdleEventHandler idleEventHandler;
    private final YunChargeMessageCodec yunChargeMessageCodec;
    private final BizHandler bizHandler;


    public ServerChannelInitializer(GatewayProperties gatewayProperties, MaxConnectionLimitHandler maxConnectionLimitHandler, IdleEventHandler idleEventHandler, YunChargeMessageCodec yunChargeMessageCodec, BizHandler bizHandler) {
        this.gatewayProperties = gatewayProperties;
        this.maxConnectionLimitHandler = maxConnectionLimitHandler;
        this.idleEventHandler = idleEventHandler;
        this.yunChargeMessageCodec = yunChargeMessageCodec;
        this.bizHandler = bizHandler;
    }

    @Override
    protected void initChannel(SocketChannel ch) {
        ChannelPipeline pipeline = ch.pipeline();
        pipeline.addLast(maxConnectionLimitHandler);
        pipeline.addLast(new IdleStateHandler(gatewayProperties.getHeartbeat().getReaderIdleTime(), 0, 0));
        pipeline.addLast(idleEventHandler);
        pipeline.addLast(new YunChargeFrameDecoder());
        pipeline.addLast(yunChargeMessageCodec);
    }
}
