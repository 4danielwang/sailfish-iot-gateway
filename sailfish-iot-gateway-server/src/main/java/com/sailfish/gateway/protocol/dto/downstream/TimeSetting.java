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

    /**
     * 桩编号 BCD 码 7
     */
    private String pileCode;

    /**
     * 当前时间 BIN 码 7 CP56Time2a 格式
     */
    private LocalDateTime currentTime;
}
