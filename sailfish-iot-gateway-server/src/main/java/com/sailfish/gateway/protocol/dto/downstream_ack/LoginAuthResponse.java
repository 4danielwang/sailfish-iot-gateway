package com.sailfish.gateway.protocol.dto.downstream_ack;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;
import java.time.LocalDateTime;

/**
 * 0x02 登录认证应答
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x02,
        direction = MessageDirection.DOWNSTREAM_REPLY,
        description = "登录认证应答"
)
public class LoginAuthResponse {

    /**
     * 桩编码 (BCD码 7字节，不足7位补0)
     */
    private String pileCode;

    /**
     * 结果 (BIN码 1字节)
     * 0x00：成功，0x01：失败
     */
    private byte result;

    public LoginAuthResponse() {
    }

    public LoginAuthResponse(String pileCode, byte result) {
        this.pileCode = pileCode;
        this.result = result;
    }

    // Getters and Setters
    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public byte getResult() {
        return result;
    }

    public void setResult(byte result) {
        this.result = result;
    }

    @Override
    public String toString() {
        return "LoginAuthResponse{" +
                "pileCode='" + pileCode + '\'' +
                ", result=" + result +
                '}';
    }
}
