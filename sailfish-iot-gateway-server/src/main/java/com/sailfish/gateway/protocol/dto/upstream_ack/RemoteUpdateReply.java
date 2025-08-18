package com.sailfish.gateway.protocol.dto.upstream_ack;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x93 远程升级应答
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = (byte) 0x93,
        direction = MessageDirection.UPSTREAM_REPLY,
        description = "远程升级应答"
)
public class RemoteUpdateReply {

    private String pileCode;
    private byte updateStatus;

    public RemoteUpdateReply() {
    }

    public RemoteUpdateReply(String pileCode, byte updateStatus) {
        this.pileCode = pileCode;
        this.updateStatus = updateStatus;
    }

    // Getters and Setters

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public byte getUpdateStatus() {
        return updateStatus;
    }

    public void setUpdateStatus(byte updateStatus) {
        this.updateStatus = updateStatus;
    }

    @Override
    public String toString() {
        return "RemoteUpdateReply{" +
                "pileCode='" + pileCode + '\'' +
                ", updateStatus=" + updateStatus +
                '}';
    }
}
