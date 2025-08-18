package com.sailfish.gateway.protocol.dto.downstream_ack;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x06 计费模型验证应答
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x06,
        direction = MessageDirection.DOWNSTREAM_REPLY,
        description = "计费模型验证应答"
)
public class BillingModelValidationResponse {

    private String pileCode;
    private String billingModelNo;
    private byte validationResult;

    public BillingModelValidationResponse() {
    }

    public BillingModelValidationResponse(String pileCode, String billingModelNo, byte validationResult) {
        this.pileCode = pileCode;
        this.billingModelNo = billingModelNo;
        this.validationResult = validationResult;
    }

    // Getters and Setters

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

    public byte getValidationResult() {
        return validationResult;
    }

    public void setValidationResult(byte validationResult) {
        this.validationResult = validationResult;
    }

    @Override
    public String toString() {
        return "BillingModelValidationResponse{" +
                "pileCode='" + pileCode + '\'' +
                ", billingModelNo='" + billingModelNo + '\'' +
                ", validationResult=" + validationResult +
                '}';
    }
}

