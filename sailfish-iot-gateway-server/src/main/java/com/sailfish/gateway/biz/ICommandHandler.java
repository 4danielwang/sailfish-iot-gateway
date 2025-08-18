package com.sailfish.gateway.biz;

import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import com.sailfish.gateway.session.Session;

/**
 * 命令处理接口
 *
 * @author sailfish
 * @date 2024-07-31
 */
public interface ICommandHandler<T> {

    /**
     * 处理具体的业务指令
     *
     * @param session 会话
     * @param message 消息
     */
    void handle(Session session, YunChargeMessage<T> message);
}
