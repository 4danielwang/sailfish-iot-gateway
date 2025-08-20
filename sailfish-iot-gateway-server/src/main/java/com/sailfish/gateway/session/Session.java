package com.sailfish.gateway.session;

import io.netty.channel.Channel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * 封装客户端连接的所有状态信息
 *
 * @author sailfish
 * @date 2024-07-31
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Session {

    /**
     * 设备唯一标识
     */
    private String deviceId;

    /**
     * 连接通道
     */
    private Channel channel;

    /**
     * 会话序列号
     */
    private final AtomicInteger sequenceNumber = new AtomicInteger(0);

    /**
     * 最近心跳时间
     */
    private LocalDateTime lastHeartbeatTime;

    /**
     * 是否登录
     */
    private boolean isAuthenticated;

    /**
     * 获取下一个序列号,溢出后归 0
     * 序列号使用short类型(0-65535)
     *
     * @return 序列号
     */
    public short getNextSequence() {
        int currentValue = sequenceNumber.getAndIncrement();
        if (currentValue >= 65535) {
            sequenceNumber.set(0);
            return 0;
        }
        return (short) currentValue;
    }

    public void updateLastHeartbeatTime() {
        this.lastHeartbeatTime = LocalDateTime.now();
    }

    public void markAsAuthenticated(String deviceId) {
        this.deviceId = deviceId;
        this.isAuthenticated = true;
        updateLastHeartbeatTime();
    }

    public void close() {
        if (this.channel != null && this.channel.isActive()) {
            this.channel.close();
        }
    }
}
