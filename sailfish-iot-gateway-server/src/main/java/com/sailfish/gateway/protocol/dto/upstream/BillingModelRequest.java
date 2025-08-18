package com.sailfish.gateway.protocol.dto.upstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x09 计费模型请求
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x09,
        direction = MessageDirection.UPSTREAM,
        description = "计费模型请求",
        needReply = true
)
public class BillingModelRequest {

    /**
     * 桩编号 (BCD 码 7字节，不足7位补0)
     */
    private String pileCode;

    public BillingModelRequest() {
    }

    public BillingModelRequest(String pileCode) {
        this.pileCode = pileCode;
    }

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    @Override
    public String toString() {
        return "BillingModelRequest{" +
                "pileCode='" + pileCode + '\'' +
                '}';
    }
}
