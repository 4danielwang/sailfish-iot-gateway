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

    /**
     * 桩编号 BCD 码 7 不足 7 位补 0
     */
    private String pileCode;

    /**
     * 计费模型编号 BCD 码 2
     */
    private String billingModelNo;

    /**
     * 验证结果 BIN 码 1 0x00 桩计费模型与平台一致 0x01 桩计费模型与平台不一致
     */
    private Integer validationResult;
}

