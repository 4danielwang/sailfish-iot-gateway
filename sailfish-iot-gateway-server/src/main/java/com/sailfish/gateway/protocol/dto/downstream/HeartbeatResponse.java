package com.sailfish.gateway.protocol.dto.downstream;


import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x04 心跳应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class HeartbeatResponse {

    private String pileCode;
    private byte gunNo;
    private byte heartbeatAck;

    public HeartbeatResponse(String pileCode, byte gunNo, byte heartbeatAck) {
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.heartbeatAck = heartbeatAck;
    }
}
