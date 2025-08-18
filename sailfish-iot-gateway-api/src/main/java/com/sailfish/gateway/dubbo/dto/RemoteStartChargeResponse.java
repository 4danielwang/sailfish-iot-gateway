package com.sailfish.gateway.dubbo.dto;

import java.io.Serializable;

/**
 * 远程启动充电的最终响应 DTO
 *
 * @author sailfish
 * @date 2024/7/3 14:05
 */
public class RemoteStartChargeResponse implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 启动结果 (0x00: 失败, 0x01: 成功)
     */
    private int startResult;

    /**
     * 失败原因 (0x00: 无, 0x01: 设备不匹配, 0x02: 枪已在充电, 等)
     */
    private int failReason;

    /**
     * 额外信息，用于网关层面的错误，例如设备不在线
     */
    private String message;

    public RemoteStartChargeResponse() {
    }

    public RemoteStartChargeResponse(int startResult, int failReason, String message) {
        this.startResult = startResult;
        this.failReason = failReason;
        this.message = message;
    }

    public static RemoteStartChargeResponse success() {
        return new RemoteStartChargeResponse(1, 0, "启动成功");
    }

    public static RemoteStartChargeResponse failure(int failReason, String message) {
        return new RemoteStartChargeResponse(0, failReason, message);
    }


    // Getters and Setters

    public int getStartResult() {
        return startResult;
    }

    public void setStartResult(int startResult) {
        this.startResult = startResult;
    }

    public int getFailReason() {
        return failReason;
    }

    public void setFailReason(int failReason) {
        this.failReason = failReason;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    @Override
    public String toString() {
        return "RemoteStartChargeResponse{" +
                "startResult=" + startResult +
                ", failReason=" + failReason +
                ", message='" + message + '\'' +
                '}';
    }
}
