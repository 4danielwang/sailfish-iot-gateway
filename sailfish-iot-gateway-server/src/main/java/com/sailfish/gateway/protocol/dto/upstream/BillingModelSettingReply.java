package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x57 计费模型设置应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class BillingModelSettingReply {

    private String pileCode;
    private byte result;

    public BillingModelSettingReply(String pileCode, byte result) {
        this.pileCode = pileCode;
        this.result = result;
    }
}
