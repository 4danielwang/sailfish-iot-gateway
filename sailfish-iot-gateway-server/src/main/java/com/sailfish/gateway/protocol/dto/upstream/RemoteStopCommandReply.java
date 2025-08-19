package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x35 远程停止充电指令应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteStopCommandReply {

    private String pileCode;
    private byte gunNo;
    private byte stopResult;
    private byte failReason;

    public RemoteStopCommandReply(String pileCode, byte gunNo, byte stopResult, byte failReason) {
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.stopResult = stopResult;
        this.failReason = failReason;
    }
}
