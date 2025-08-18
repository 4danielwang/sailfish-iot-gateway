package com.sailfish.gateway.protocol.dto.downstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x36 远程停止充电指令
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x36,
        direction = MessageDirection.DOWNSTREAM,
        description = "远程停止充电指令"
)
public class RemoteStopCommandRequest {

    private String pileCode;
    private byte gunNo;

    public RemoteStopCommandRequest() {
    }

    public RemoteStopCommandRequest(String pileCode, byte gunNo) {
        this.pileCode = pileCode;
        this.gunNo = gunNo;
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

    @Override
    public String toString() {
        return "RemoteStopCommandRequest{" +
                "pileCode='" + pileCode + '\'' +
                ", gunNo=" + gunNo +
                '}';
    }
}
