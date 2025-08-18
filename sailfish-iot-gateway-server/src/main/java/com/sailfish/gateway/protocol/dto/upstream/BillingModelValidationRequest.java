package com.sailfish.gateway.protocol.dto.upstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x05 计费模型验证请求
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x05,
        direction = MessageDirection.UPSTREAM,
        description = "计费模型验证请求",
        needReply = true
)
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
