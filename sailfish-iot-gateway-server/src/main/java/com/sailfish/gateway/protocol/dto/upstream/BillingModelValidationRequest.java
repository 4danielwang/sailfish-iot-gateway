package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x05 计费模型验证请求
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class BillingModelValidationRequest {

    /**
     * 桩编号 (BCD 码 7字节)
     */
    private String pileCode;

    /**
     * 计费模型编号 (BCD 码 2字节)
     */
    private String billingModelNo;

    public BillingModelValidationRequest(String pileCode, String billingModelNo) {
        this.pileCode = pileCode;
        this.billingModelNo = billingModelNo;
    }
}
