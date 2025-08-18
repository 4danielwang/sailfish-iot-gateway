package com.sailfish.gateway.protocol.dto.downstream_ack;

import java.time.LocalDateTime;

/**
 * 0x55 时间设置应答
 *
 * @author sailfish
 */
public class TimeSettingReply {

    private String pileCode;
    private LocalDateTime currentTime;

    public TimeSettingReply() {
    }

    public TimeSettingReply(String pileCode, LocalDateTime currentTime) {
        this.pileCode = pileCode;
        this.currentTime = currentTime;
    }

    // Getters and Setters

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public LocalDateTime getCurrentTime() {
        return currentTime;
    }

    public void setCurrentTime(LocalDateTime currentTime) {
        this.currentTime = currentTime;
    }

    @Override
    public String toString() {
        return "TimeSettingReply{" +
                "pileCode='" + pileCode + '\'' +
                ", currentTime=" + currentTime +
                '}';
    }
}
