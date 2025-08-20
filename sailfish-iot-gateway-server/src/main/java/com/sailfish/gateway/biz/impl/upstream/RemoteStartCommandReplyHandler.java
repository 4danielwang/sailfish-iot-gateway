package com.sailfish.gateway.biz.impl.upstream;

import com.sailfish.gateway.biz.IUpstreamCommandHandler;
import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.protocol.dto.upstream.RemoteStartCommandReply;
import com.sailfish.gateway.session.PendingRequestManager;
import com.sailfish.gateway.session.Session;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * 远程开机命令回复处理器
 *
 * @author sailfish
 * @date 2024/7/26
 */
@Slf4j
@Component
@CommandHandler(frameType = 0x33)
public class RemoteStartCommandReplyHandler implements IUpstreamCommandHandler<RemoteStartCommandReply> {

    @Autowired
    private PendingRequestManager pendingRequestManager;

    @Override
    public void handle(Session session, YunChargeMessage<RemoteStartCommandReply> message) {
        log.info("接收到远程开机命令回复: {}", message.getBody());
        // TODO: 处理远程开机命令回复逻辑
    }
}
