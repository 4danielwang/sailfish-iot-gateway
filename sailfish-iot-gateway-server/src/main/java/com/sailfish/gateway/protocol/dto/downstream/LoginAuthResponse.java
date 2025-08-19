package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x02 登录认证应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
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

    public LoginAuthResponse(String pileCode, byte result) {
        this.pileCode = pileCode;
        this.result = result;
    }
}
