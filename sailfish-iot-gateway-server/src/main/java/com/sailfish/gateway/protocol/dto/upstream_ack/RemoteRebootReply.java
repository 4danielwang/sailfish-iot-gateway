package com.sailfish.gateway.protocol.dto.upstream_ack;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x91 远程重启应答
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = (byte) 0x91,
        direction = MessageDirection.UPSTREAM_REPLY,
        description = "远程重启应答"
)
public class RemoteRebootReply {

    private String pileCode;
    private byte result;

    public RemoteRebootReply() {
    }

    public RemoteRebootReply(String pileCode, byte result) {
        this.pileCode = pileCode;
        this.result = result;
    }

    // Getters and Setters

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public byte getResult() {
        return result;
    }

    public void setResult(byte result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "RemoteRebootReply{" +
                "pileCode='" + pileCode + '\'' +
                ", result=" + result +
                '}';
    }
}
