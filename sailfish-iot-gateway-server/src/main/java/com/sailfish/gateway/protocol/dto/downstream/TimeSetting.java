package com.sailfish.gateway.protocol.dto.downstream;

import java.time.LocalDateTime;

/**
 * 0x56 时间设置
 *
 * @author sailfish
 */
public class TimeSetting {

    private String pileCode;
    private LocalDateTime currentTime;

    public TimeSetting() {
    }

    public TimeSetting(String pileCode, LocalDateTime currentTime) {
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
        return "TimeSetting{" +
                "pileCode='" + pileCode + '\'' +
                ", currentTime=" + currentTime +
                '}';
    }
}
