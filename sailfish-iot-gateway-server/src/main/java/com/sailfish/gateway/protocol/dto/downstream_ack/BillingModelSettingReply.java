package com.sailfish.gateway.protocol.dto.downstream_ack;

/**
 * 0x57 计费模型设置应答
 *
 * @author sailfish
 */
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
