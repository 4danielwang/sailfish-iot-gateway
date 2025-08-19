package com.sailfish.gateway.protocol.dto.upstream;


import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x09 计费模型请求
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class BillingModelRequest {

    /**
     * 桩编号 (BCD 码 7字节，不足7位补0)
     */
    private String pileCode;

    public BillingModelRequest(String pileCode) {
        this.pileCode = pileCode;
    }
}
