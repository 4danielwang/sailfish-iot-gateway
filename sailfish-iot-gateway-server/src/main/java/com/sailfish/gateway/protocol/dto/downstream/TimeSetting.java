package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 0x56 时间设置
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class TimeSetting {

    private String pileCode;
    private LocalDateTime currentTime;

    public TimeSetting(String pileCode, LocalDateTime currentTime) {
        this.pileCode = pileCode;
        this.currentTime = currentTime;
    }
}
