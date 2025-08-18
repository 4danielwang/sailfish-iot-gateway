package com.sailfish.gateway.bootstrap;

import com.sailfish.gateway.config.GatewayProperties;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelOption;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.SocketChannel;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import javax.annotation.PreDestroy;

@Component
public class GatewayServer implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(GatewayServer.class);

    private final GatewayProperties gatewayProperties;
    private final ChannelInitializer<SocketChannel> channelInitializer;

    private EventLoopGroup bossGroup;
    private EventLoopGroup workerGroup;
    private ChannelFuture channelFuture;

    public GatewayServer(GatewayProperties gatewayProperties, ChannelInitializer<SocketChannel> channelInitializer) {
        this.gatewayProperties = gatewayProperties;
        this.channelInitializer = channelInitializer;
    }

    @Override
    public void run(String... args) throws Exception {
        start();
    }

    public void start() throws InterruptedException {
        bossGroup = new NioEventLoopGroup(gatewayProperties.getServer().getBossThreads());
        workerGroup = new NioEventLoopGroup(gatewayProperties.getServer().getWorkerThreads());

        ServerBootstrap bootstrap = new ServerBootstrap();
        bootstrap.group(bossGroup, workerGroup)
                .channel(NioServerSocketChannel.class)
                .option(ChannelOption.SO_BACKLOG, 1024)
                .childOption(ChannelOption.SO_KEEPALIVE, true)
                .childHandler(channelInitializer);

        channelFuture = bootstrap.bind(gatewayProperties.getServer().getPort()).sync();
        if (channelFuture.isSuccess()) {
            log.info("Gateway server started on port: {}", gatewayProperties.getServer().getPort());
        }
    }

    @PreDestroy
    public void stop() {
        if (bossGroup != null) {
            bossGroup.shutdownGracefully();
        }
        if (workerGroup != null) {
            workerGroup.shutdownGracefully();
        }
        if (channelFuture != null) {
            channelFuture.channel().closeFuture().syncUninterruptibly();
        }
        log.info("Gateway server stopped.");
    }
}
