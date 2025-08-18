package com.sailfish.gateway.protocol.dto.upstream_ack;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x57 计费模型设置应答
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x57,
        direction = MessageDirection.UPSTREAM_REPLY,
        description = "计费模型设置应答"
)
public class BillingModelSettingReply {

    private String pileCode;
    private byte result;

    public BillingModelSettingReply() {
    }

    public BillingModelSettingReply(String pileCode, byte result) {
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
        return "BillingModelSettingReply{" +
                "pileCode='" + pileCode + '\'' +
                ", result=" + result +
                '}';
    }
}
