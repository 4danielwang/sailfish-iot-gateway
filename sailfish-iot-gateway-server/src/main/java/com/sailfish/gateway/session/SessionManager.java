package com.sailfish.gateway.session;

import io.netty.channel.Channel;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

/**
 * @author sailfish
 * @date 2024-07-31
 */
@Slf4j
@Component
public class SessionManager {
    private final ConcurrentHashMap<String, Session> deviceIdToSessionMap = new ConcurrentHashMap<>();
    private final ConcurrentHashMap<Channel, Session> channelToSessionMap = new ConcurrentHashMap<>();

    /**
     * 获取或创建会话。
     * <p>
     * 这是一个原子操作，确保对于一个给定的channel，只有一个session实例被创建。
     *
     * @param channel Netty channel
     * @return 现有或新创建的会话
     */
    public Session getOrCreateSession(Channel channel) {
        // computeIfAbsent 保证了原子性：如果channel不存在于map中，则执行lambda创建新的session并放入map，然后返回新的session；
        // 如果已存在，则直接返回现有的session。
        return channelToSessionMap.computeIfAbsent(channel, k -> {
            Session newSession = Session.builder()
                    .channel(channel)
                    .build();
            log.info("New session created for channel [{}]", channel.id().asShortText());

            // 监听连接关闭事件，自动清理会话
            channel.closeFuture().addListener(future -> {
                log.info("Channel [{}] is closed, cleaning up session.",
                        channel.id().asShortText());
                logout(channel);
            });

            return newSession;
        });
    }


    public synchronized Session login(Channel channel, String deviceId) {
        // 幂等性处理：如果该设备已经登录，则关闭旧的连接
        if (deviceIdToSessionMap.containsKey(deviceId)) {
            Session oldSession = deviceIdToSessionMap.get(deviceId);
            if (oldSession != null && oldSession.getChannel() != channel) {
                log.warn("Device [{}] has logged in from a new channel [{}], closing the old one [{}].",
                        deviceId, channel.id().asShortText(), oldSession.getChannel().id().asShortText());
                oldSession.close();
                removeSession(oldSession);
            }
        }

        Session newSession = Session.builder()
                .deviceId(deviceId)
                .channel(channel)
                .build();
        newSession.markAsAuthenticated(deviceId);

        // 添加新的会话
        deviceIdToSessionMap.put(deviceId, newSession);
        channelToSessionMap.put(channel, newSession);

        // 监听连接关闭事件，自动清理会话
        channel.closeFuture().addListener(future -> {
            log.info("Channel [{}] is closed, cleaning up session for device [{}].",
                    channel.id().asShortText(), deviceId);
            logout(channel);
        });

        log.info("Device [{}] logged in successfully with channel [{}]. Total sessions: {}",
                deviceId, channel.id().asShortText(), deviceIdToSessionMap.size());
        return newSession;
    }

    public void logout(Channel channel) {
        Session session = channelToSessionMap.get(channel);
        if (session != null) {
            // 断开连接时重置序列号
            session.getSequenceNumber().set(0);
            removeSession(session);
            log.info("Device [{}] logged out. Total sessions: {}", session.getDeviceId(), deviceIdToSessionMap.size());
        }
    }


    private synchronized void removeSession(Session session) {
        if (session == null) {
            return;
        }
        deviceIdToSessionMap.remove(session.getDeviceId());
        channelToSessionMap.remove(session.getChannel());
    }

    public Optional<Session> getSessionByDeviceId(String deviceId) {
        return Optional.ofNullable(deviceIdToSessionMap.get(deviceId));
    }

    public Session getSessionByChannel(Channel channel) {
        return channelToSessionMap.get(channel);
    }

    public boolean isAuthenticated(Channel channel) {
        Session session = getSessionByChannel(channel);
        return session != null && session.isAuthenticated();
    }
}
