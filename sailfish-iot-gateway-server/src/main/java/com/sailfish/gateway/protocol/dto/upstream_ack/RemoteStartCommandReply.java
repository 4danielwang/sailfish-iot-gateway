package com.sailfish.gateway.protocol.dto.upstream_ack;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x33 远程启动充电指令应答
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x33,
        direction = MessageDirection.UPSTREAM_REPLY,
        description = "远程启动充电指令应答"
)
public class RemoteStartCommandReply {

    private String transactionNo;
    private String pileCode;
    private byte gunNo;
    private byte startResult;
    private byte failReason;

    public RemoteStartCommandReply() {
    }

    public RemoteStartCommandReply(String transactionNo, String pileCode, byte gunNo, byte startResult, byte failReason) {
        this.transactionNo = transactionNo;
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.startResult = startResult;
        this.failReason = failReason;
    }

    // Getters and Setters

    public String getTransactionNo() {
        return transactionNo;
    }

    public void setTransactionNo(String transactionNo) {
        this.transactionNo = transactionNo;
    }

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public byte getGunNo() {
        return gunNo;
    }

    public void setGunNo(byte gunNo) {
        this.gunNo = gunNo;
    }

    public byte getStartResult() {
        return startResult;
    }

    public void setStartResult(byte startResult) {
        this.startResult = startResult;
    }

    public byte getFailReason() {
        return failReason;
    }

    public void setFailReason(byte failReason) {
        this.failReason = failReason;
    }

    @Override
    public String toString() {
        return "RemoteStartCommandReply{" +
                "transactionNo='" + transactionNo + '\'' +
                ", pileCode='" + pileCode + '\'' +
                ", gunNo=" + gunNo +
                ", startResult=" + startResult +
                ", failReason=" + failReason +
                '}';
    }
}
