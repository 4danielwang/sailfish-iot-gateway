package com.sailfish.gateway.session;

import io.netty.util.HashedWheelTimer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * 管理待处理的下行请求，支持所有类型的异步响应
 *
 * @author sailfish
 * @date 2024/7/3 14:20
 */
@Slf4j
@Component
public class PendingRequestManager {

    private final ConcurrentHashMap<String, CompletableFuture<?>> pendingRequests = new ConcurrentHashMap<>();
    private final HashedWheelTimer timer = new HashedWheelTimer();

    /**
     * 添加一个新的待处理请求
     *
     * @param deviceId    设备ID
     * @param sequenceId  序列号
     * @param future      与请求关联的 CompletableFuture
     * @param timeoutSec  超时时间（秒）
     * @param <T>         响应类型
     */
    public <T> void addRequest(String deviceId, short sequenceId, CompletableFuture<T> future, long timeoutSec) {
        String key = generateKey(deviceId, sequenceId);
        pendingRequests.put(key, future);

        // 设置超时任务
        timer.newTimeout(timeout -> {
            CompletableFuture<?> pendingFuture = pendingRequests.remove(key);
            if (pendingFuture != null && !pendingFuture.isDone()) {
                log.warn("请求超时，设备ID: {}, 序列号: {}", deviceId, sequenceId);
                pendingFuture.completeExceptionally(new TimeoutException("Request timed out after " + timeoutSec + " seconds"));
            }
        }, timeoutSec, TimeUnit.SECONDS);

        log.debug("添加新的待处理请求，设备ID: {}, 序列号: {}, 超时: {}s", deviceId, sequenceId, timeoutSec);
    }

    /**
     * 完成一个待处理的请求
     *
     * @param deviceId   设备ID
     * @param sequenceId 序列号
     * @param response   设备的响应
     * @param <T>        响应类型
     */
    @SuppressWarnings("unchecked")
    public <T> void completeRequest(String deviceId, short sequenceId, T response) {
        String key = generateKey(deviceId, sequenceId);
        CompletableFuture<T> future = (CompletableFuture<T>) pendingRequests.remove(key);
        if (future != null) {
            future.complete(response);
            log.debug("完成待处理请求，设备ID: {}, 序列号: {}, 响应: {}", deviceId, sequenceId, response);
        } else {
            log.warn("未找到匹配的待处理请求，可能已超时或重复响应，设备ID: {}, 序列号: {}", deviceId, sequenceId);
        }
    }

    /**
     * 使请求异常完成
     *
     * @param deviceId    设备ID
     * @param sequenceId  序列号
     * @param throwable   异常
     */
    public void completeExceptionally(String deviceId, short sequenceId, Throwable throwable) {
        String key = generateKey(deviceId, sequenceId);
        CompletableFuture<?> future = pendingRequests.remove(key);
        if (future != null) {
            future.completeExceptionally(throwable);
            log.debug("请求异常完成，设备ID: {}, 序列号: {}, 异常: {}", deviceId, sequenceId, throwable.getMessage());
        } else {
            log.warn("未找到匹配的待处理请求，无法设置异常，设备ID: {}, 序列号: {}", deviceId, sequenceId);
        }
    }

    /**
     * 检查是否存在特定的待处理请求
     *
     * @param deviceId   设备ID
     * @param sequenceId 序列号
     * @return 是否存在
     */
    public boolean hasPendingRequest(String deviceId, short sequenceId) {
        return pendingRequests.containsKey(generateKey(deviceId, sequenceId));
    }

    /**
     * 生成请求的唯一Key
     */
    private String generateKey(String deviceId, short sequenceId) {
        return deviceId + "_" + sequenceId;
    }

    /**
     * 获取当前待处理请求数量
     */
    public int getPendingRequestCount() {
        return pendingRequests.size();
    }

    /**
     * 清除指定设备的所有待处理请求
     *
     * @param deviceId 设备ID
     * @param cause 原因
     */
    public void clearDeviceRequests(String deviceId, Throwable cause) {
        pendingRequests.entrySet().removeIf(entry -> {
            String key = entry.getKey();
            if (key.startsWith(deviceId + "_")) {
                CompletableFuture<?> future = entry.getValue();
                if (future != null && !future.isDone()) {
                    future.completeExceptionally(cause);
                }
                return true;
            }
            return false;
        });
        log.info("已清除设备[{}]的所有待处理请求", deviceId);
    }

    // 可在应用关闭时停止timer
    public void stop() {
        timer.stop();
    }
}
