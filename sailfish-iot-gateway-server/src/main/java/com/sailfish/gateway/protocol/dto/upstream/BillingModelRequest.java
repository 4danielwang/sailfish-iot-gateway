package com.sailfish.gateway.protocol.dto.upstream;


/**
 * 0x09 计费模型请求
 *
 * @author sailfish
 */
public class BillingModelRequest {

    /**
     * 桩编号 (BCD 码 7字节，不足7位补0)
     */
    private String pileCode;

    public BillingModelRequest() {
    }

    public BillingModelRequest(String pileCode) {
        this.pileCode = pileCode;
    }

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    @Override
    public String toString() {
        return "BillingModelRequest{" +
                "pileCode='" + pileCode + '\'' +
                '}';
    }
}
