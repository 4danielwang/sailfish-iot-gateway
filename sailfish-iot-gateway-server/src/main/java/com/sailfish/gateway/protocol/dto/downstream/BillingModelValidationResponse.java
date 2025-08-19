package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x06 计费模型验证应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class BillingModelValidationResponse {

    private String pileCode;
    private String billingModelNo;
    private byte validationResult;

    public BillingModelValidationResponse(String pileCode, String billingModelNo, byte validationResult) {
        this.pileCode = pileCode;
        this.billingModelNo = billingModelNo;
        this.validationResult = validationResult;
    }
}

