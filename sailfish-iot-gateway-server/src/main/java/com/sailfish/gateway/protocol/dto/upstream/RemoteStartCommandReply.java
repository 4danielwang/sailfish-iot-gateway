package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x33 远程启动充电指令应答
 *
 * @author sailfish
 *
 **/
@Data
@NoArgsConstructor
public class RemoteStartCommandReply {

    private String transactionNo;
    private String pileCode;
    private byte gunNo;
    private byte startResult;
    private byte failReason;

    public RemoteStartCommandReply(String transactionNo, String pileCode, byte gunNo, byte startResult, byte failReason) {
        this.transactionNo = transactionNo;
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.startResult = startResult;
        this.failReason = failReason;
    }
}
