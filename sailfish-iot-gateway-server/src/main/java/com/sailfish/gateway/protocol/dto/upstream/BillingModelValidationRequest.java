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
     * 桩编号 BCD 码 7 不足 7 位补 0
     */
    private String pileCode;

    /**
     * 计费模型编号 BCD 码 2 首次连接到平台时置零
     */
    private String billingModelNo;

    public BillingModelValidationRequest(String pileCode, String billingModelNo) {
        this.pileCode = pileCode;
        this.billingModelNo = billingModelNo;
    }
}
