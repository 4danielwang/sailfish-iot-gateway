package com.sailfish.gateway.protocol.dto.upstream_ack;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x35 远程停止充电指令应答
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x35,
        direction = MessageDirection.UPSTREAM_REPLY,
        description = "远程停止充电指令应答"
)
public class RemoteStopCommandReply {

    private String pileCode;
    private byte gunNo;
    private byte stopResult;
    private byte failReason;

    public RemoteStopCommandReply() {
    }

    public RemoteStopCommandReply(String pileCode, byte gunNo, byte stopResult, byte failReason) {
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.stopResult = stopResult;
        this.failReason = failReason;
    }

    // Getters and Setters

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

    public byte getStopResult() {
        return stopResult;
    }

    public void setStopResult(byte stopResult) {
        this.stopResult = stopResult;
    }

    public byte getFailReason() {
        return failReason;
    }

    public void setFailReason(byte failReason) {
        this.failReason = failReason;
    }

    @Override
    public String toString() {
        return "RemoteStopCommandReply{" +
                "pileCode='" + pileCode + '\'' +
                ", gunNo=" + gunNo +
                ", stopResult=" + stopResult +
                ", failReason=" + failReason +
                '}';
    }
}
