package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * 0x55 时间设置应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class TimeSettingReply {

    private String pileCode;
    private LocalDateTime currentTime;

    public TimeSettingReply(String pileCode, LocalDateTime currentTime) {
        this.pileCode = pileCode;
        this.currentTime = currentTime;
    }
}
