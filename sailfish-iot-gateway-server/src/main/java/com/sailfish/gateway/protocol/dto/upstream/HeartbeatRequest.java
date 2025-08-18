package com.sailfish.gateway.protocol.dto.upstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x03 心跳上报
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x03,
        direction = MessageDirection.UPSTREAM,
        description = "心跳上报"
)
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


    public HeartbeatRequest() {
    }

    public HeartbeatRequest(String pileCode, byte gunNo, byte gunStatus) {
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.gunStatus = gunStatus;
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

    public byte getGunStatus() {
        return gunStatus;
    }

    public void setGunStatus(byte gunStatus) {
        this.gunStatus = gunStatus;
    }

    @Override
    public String toString() {
        return "HeartbeatRequest{" +
                "pileCode='" + pileCode + '\'' +
                ", gunNo=" + gunNo +
                ", gunStatus=" + gunStatus +
                '}';
    }
}
