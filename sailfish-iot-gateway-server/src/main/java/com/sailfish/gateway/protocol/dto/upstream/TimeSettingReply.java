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

    /**
     * 桩编号 BCD 码 7
     */
    private String pileCode;

    /**
     * 当前时间 BIN 码 7 CP56Time2a 格式
     */
    private LocalDateTime currentTime;
}
