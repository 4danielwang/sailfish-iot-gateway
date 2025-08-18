package com.sailfish.gateway.protocol.dto.downstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x92 远程重启
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = (byte) 0x92,
        direction = MessageDirection.DOWNSTREAM,
        description = "远程重启",
        needReply = true
)
public class RemoteReboot {

    private String pileCode;
    private byte control;

    public RemoteReboot() {
    }

    public RemoteReboot(String pileCode, byte control) {
        this.pileCode = pileCode;
        this.control = control;
    }

    // Getters and Setters

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public byte getControl() {
        return control;
    }

    public void setControl(byte control) {
        this.control = control;
    }

    @Override
    public String toString() {
        return "RemoteReboot{" +
                "pileCode='" + pileCode + '\'' +
                ", control=" + control +
                '}';
    }
}
