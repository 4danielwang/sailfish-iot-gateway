package com.sailfish.gateway.dubbo;

import com.sailfish.gateway.dubbo.dto.RemoteStartChargeRequest;
import com.sailfish.gateway.dubbo.dto.RemoteStartChargeResponse;

import java.util.concurrent.CompletableFuture;

/**
 * 设备远程控制 Dubbo 服务接口
 *
 * @author sailfish
 * @date 2024/7/3 14:10
 */
public interface IDeviceControlService {

    /**
     * 异步远程启动充电
     * <p>
     * 该方法会立即返回一个 CompletableFuture，调用方可以通过此 Future 在未来的某个时间点获取设备的最终响应结果。
     *
     * @param request 远程启动充电的请求参数
     * @return 一个 CompletableFuture，最终会包含远程启动的结果
     */
    CompletableFuture<RemoteStartChargeResponse> remoteStartCharge(RemoteStartChargeRequest request);

}
