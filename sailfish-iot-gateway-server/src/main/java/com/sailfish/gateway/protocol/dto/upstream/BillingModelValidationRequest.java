package com.sailfish.gateway.protocol.dto.upstream;

/**
 * 0x05 计费模型验证请求
 *
 * @author sailfish
 */
public class BillingModelValidationRequest {

    /**
     * 桩编号 (BCD 码 7字节)
     */
    private String pileCode;

    /**
     * 计费模型编号 (BCD 码 2字节)
     */
    private String billingModelNo;


    public BillingModelValidationRequest() {
    }

    public BillingModelValidationRequest(String pileCode, String billingModelNo) {
        this.pileCode = pileCode;
        this.billingModelNo = billingModelNo;
    }

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public String getBillingModelNo() {
        return billingModelNo;
    }

    public void setBillingModelNo(String billingModelNo) {
        this.billingModelNo = billingModelNo;
    }

    @Override
    public String toString() {
        return "BillingModelValidationRequest{" +
                "pileCode='" + pileCode + '\'' +
                ", billingModelNo='" + billingModelNo + '\'' +
                '}';
    }
}
