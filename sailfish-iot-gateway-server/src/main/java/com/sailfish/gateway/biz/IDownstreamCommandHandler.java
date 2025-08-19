package com.sailfish.gateway.biz;

import com.sailfish.gateway.session.Session;
import io.netty.channel.ChannelFuture;

/**
 * 下行指令处理器接口
 * <p>
 * 该处理器负责将业务DTO转换为协议消息并发送到设备。
 * 它返回一个 ChannelFuture，以便调用方可以监听发送操作的结果。
 *
 * @param <T> 请求的数据传输对象 (DTO) 类型
 * @author sailfish
 * @date 2024-08-01
 */
public interface IDownstreamCommandHandler<T> {

    /**
     * 处理下行指令
     *
     * @param session    设备的会话
     * @param sequenceId 消息序列号，由调用方生成
     * @param request    请求的 DTO
     * @return a {@link ChannelFuture} that will be notified when the message is sent
     */
    ChannelFuture handle(Session session, short sequenceId, T request);
}
