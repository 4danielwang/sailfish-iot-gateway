package com.sailfish.gateway.protocol.dto.downstream_ack;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

import java.time.LocalDateTime;

/**
 * 0x04 心跳应答
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x04,
        direction = MessageDirection.DOWNSTREAM_REPLY,
        description = "心跳应答"
)
public class HeartbeatResponse {

    private String pileCode;
    private byte gunNo;
    private byte heartbeatAck;

    public HeartbeatResponse() {
    }

    public HeartbeatResponse(String pileCode, byte gunNo, byte heartbeatAck) {
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.heartbeatAck = heartbeatAck;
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

    public byte getHeartbeatAck() {
        return heartbeatAck;
    }

    public void setHeartbeatAck(byte heartbeatAck) {
        this.heartbeatAck = heartbeatAck;
    }

    @Override
    public String toString() {
        return "HeartbeatResponse{" +
                "pileCode='" + pileCode + '\'' +
                ", gunNo=" + gunNo +
                ", heartbeatAck=" + heartbeatAck +
                '}';
    }
}
