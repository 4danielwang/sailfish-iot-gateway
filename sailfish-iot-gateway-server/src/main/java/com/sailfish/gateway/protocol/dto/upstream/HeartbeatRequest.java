package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x03 心跳上报
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class HeartbeatRequest {

    /**
     * 桩编码 BCD 码 7 不足 7 位补 0
     */
    private String pileCode;

    /**
     * 枪号 BCD 码 1
     */
    private Integer gunNo;

    /**
     * 枪状态 BIN 码 1 0x00：正常 0x01：故障
     */
    private Integer gunStatus;

}
