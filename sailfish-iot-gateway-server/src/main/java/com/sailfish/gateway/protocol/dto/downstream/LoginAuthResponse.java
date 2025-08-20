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
     * 桩编码 BCD 码 7 不足 7 位补 0
     */
    private String pileCode;

    /**
     * 登录结果 BIN 码 1 
     * 0x00：登录成功 
     * 0x01：登录失败
     */
    private Integer result;

    public LoginAuthResponse(String pileCode, Integer result) {
        this.pileCode = pileCode;
        this.result = result;
    }
}
