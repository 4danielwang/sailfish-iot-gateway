package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x01 登录认证请求
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class LoginAuthRequest {
    private String pileCode; // BCD 桩编码
    private byte pileType; // BIN 桩类型
    private byte gunNumber; // BIN 枪口数量
    private byte protocolVersion; // BIN 通信协议版本
    private String programVersion; // ASCII 程序版本号
    private byte networkLinkType; // BIN 网络链接类型
    private String simCardNumber; // BCD SIM 卡号
    private byte operatorType; // BIN 运营商类型

    public LoginAuthRequest(String pileCode, byte pileType, byte gunNumber, byte protocolVersion, String programVersion, byte networkLinkType, String simCardNumber, byte operatorType) {
        this.pileCode = pileCode;
        this.pileType = pileType;
        this.gunNumber = gunNumber;
        this.protocolVersion = protocolVersion;
        this.programVersion = programVersion;
        this.networkLinkType = networkLinkType;
        this.simCardNumber = simCardNumber;
        this.operatorType = operatorType;
    }
}
