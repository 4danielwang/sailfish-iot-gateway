package com.sailfish.gateway.protocol.handler;

import com.sailfish.gateway.config.GatewayProperties;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.concurrent.atomic.AtomicInteger;

@Component
@ChannelHandler.Sharable
public class MaxConnectionLimitHandler extends ChannelInboundHandlerAdapter {

    private static final Logger log = LoggerFactory.getLogger(MaxConnectionLimitHandler.class);
    private final AtomicInteger currentConnections = new AtomicInteger(0);
    private final int maxConnections;

    @Autowired
    public MaxConnectionLimitHandler(GatewayProperties gatewayProperties) {
        this.maxConnections = gatewayProperties.getServer().getMaxConnections();
    }

    @Override
    public void channelActive(ChannelHandlerContext ctx) throws Exception {
        if (currentConnections.incrementAndGet() > maxConnections) {
            log.warn("Connection limit exceeded: {}. Closing connection from {}", maxConnections, ctx.channel().remoteAddress());
            ctx.close();
        } else {
            super.channelActive(ctx);
        }
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        currentConnections.decrementAndGet();
        super.channelInactive(ctx);
    }
}
