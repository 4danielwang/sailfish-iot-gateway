package com.sailfish.gateway.protocol.dto.upstream_ack;


/**
 * 0x04 心跳应答
 *
 * @author sailfish
 */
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
