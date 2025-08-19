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
     * 桩编码 (BCD码 7字节，不足7位补0)
     */
    private String pileCode;

    /**
     * 枪号 (BCD码 1字节)
     */
    private byte gunNo;

    /**
     * 枪状态 (BIN码 1字节)
     */
    private byte gunStatus;

    public HeartbeatRequest(String pileCode, byte gunNo, byte gunStatus) {
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.gunStatus = gunStatus;
    }
}
