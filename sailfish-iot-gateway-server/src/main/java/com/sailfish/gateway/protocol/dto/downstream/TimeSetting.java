package com.sailfish.gateway.protocol.dto.downstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

import java.time.LocalDateTime;

/**
 * 0x56 时间设置
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x56,
        direction = MessageDirection.DOWNSTREAM,
        description = "时间设置",
        needReply = true
)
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
