package com.sailfish.gateway.protocol.handler;

import com.sailfish.gateway.biz.CommandHandlerFactory;
import com.sailfish.gateway.biz.ICommandHandler;
import com.sailfish.gateway.common.Constants;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.session.Session;
import com.sailfish.gateway.session.SessionManager;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.SimpleChannelInboundHandler;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;


@Slf4j
@Component
@ChannelHandler.Sharable
public class BizHandler extends SimpleChannelInboundHandler<YunChargeMessage> {

    @Autowired
    private CommandHandlerFactory commandHandlerFactory;

    @Autowired
    private SessionManager sessionManager;

    @Autowired
    @Qualifier(Constants.ThreadPool.BUSINESS_EXECUTOR)
    private Executor businessExecutor;

    @Override
    protected void channelRead0(ChannelHandlerContext ctx, YunChargeMessage msg) throws Exception {
        // 1. 获取或创建会话
        // 无论设备是否已登录，我们都确保有一个Session对象，新连接的Session为未认证状态
        Session session = sessionManager.getOrCreateSession(ctx.channel());

        byte frameType = msg.getFrameType();

        // 2. 在IO线程中进行前置检查
        // 如果会话未认证，只允许处理登录请求
        if (!session.isAuthenticated() && frameType != Constants.FrameType.LOGIN_AUTH) {
            log.warn("Channel [{}] received a non-login message [{}] from an unauthenticated session. Closing connection.",
                    ctx.channel().id().asShortText(), msg.getFrameType());
            ctx.close();
            return;
        }

        ICommandHandler handler = commandHandlerFactory.getHandler(frameType);
        if (handler == null) {
            log.error("No handler found for frameType: 0x{}", Integer.toHexString(frameType));
            return;
        }

        // 3. 将业务逻辑提交到业务线程池处理
        businessExecutor.execute(() -> {
            try {
                handler.handle(session, msg);
            } catch (Exception e) {
                log.error("Error processing message in business thread: {}, error: {}", msg, e.getMessage(), e);
            }
        });
    }

    @Override
    public void exceptionCaught(ChannelHandlerContext ctx, Throwable cause) throws Exception {
        log.error("Exception caught in BizHandler for channel [{}]: {}",
                ctx.channel().id().asShortText(), cause.getMessage(), cause);
        ctx.close();
    }

    @Override
    public void channelInactive(ChannelHandlerContext ctx) throws Exception {
        sessionManager.logout(ctx.channel());
        super.channelInactive(ctx);
    }
}
