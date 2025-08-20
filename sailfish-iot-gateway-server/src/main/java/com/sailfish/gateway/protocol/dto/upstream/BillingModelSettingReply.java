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

    /**
     * 桩编号 BCD 码 7
     */
    private String pileCode;

    /**
     * 设置结果 BIN 码 1 0x00 失败 0x01 成功
     */
    private Integer settingResult;
}
