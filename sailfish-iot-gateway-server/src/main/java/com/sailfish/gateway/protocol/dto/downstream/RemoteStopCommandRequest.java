package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x36 远程停止充电指令
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteStopCommandRequest {

    private String pileCode;
    private byte gunNo;

    public RemoteStopCommandRequest(String pileCode, byte gunNo) {
        this.pileCode = pileCode;
        this.gunNo = gunNo;
    }
}
