package com.sailfish.gateway.protocol.dto.upstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x01 登录认证请求
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x01,
        direction = MessageDirection.UPSTREAM,
        description = "登录认证请求"
)
public class LoginAuthRequest {
    private String pileCode; // BCD 桩编码
    private byte pileType; // BIN 桩类型
    private byte gunNumber; // BIN 枪口数量
    private byte protocolVersion; // BIN 通信协议版本
    private String programVersion; // ASCII 程序版本号
    private byte networkLinkType; // BIN 网络链接类型
    private String simCardNumber; // BCD SIM 卡号
    private byte operatorType; // BIN 运营商类型

    public LoginAuthRequest() {
    }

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

    // Getters and Setters
    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public byte getPileType() {
        return pileType;
    }

    public void setPileType(byte pileType) {
        this.pileType = pileType;
    }

    public byte getGunNumber() {
        return gunNumber;
    }

    public void setGunNumber(byte gunNumber) {
        this.gunNumber = gunNumber;
    }

    public byte getProtocolVersion() {
        return protocolVersion;
    }

    public void setProtocolVersion(byte protocolVersion) {
        this.protocolVersion = protocolVersion;
    }

    public String getProgramVersion() {
        return programVersion;
    }

    public void setProgramVersion(String programVersion) {
        this.programVersion = programVersion;
    }

    public byte getNetworkLinkType() {
        return networkLinkType;
    }

    public void setNetworkLinkType(byte networkLinkType) {
        this.networkLinkType = networkLinkType;
    }

    public String getSimCardNumber() {
        return simCardNumber;
    }

    public void setSimCardNumber(String simCardNumber) {
        this.simCardNumber = simCardNumber;
    }

    public byte getOperatorType() {
        return operatorType;
    }

    public void setOperatorType(byte operatorType) {
        this.operatorType = operatorType;
    }

    @Override
    public String toString() {
        return "LoginAuthRequest{" +
                "pileCode='" + pileCode + '\'' +
                ", pileType=" + pileType +
                ", gunNumber=" + gunNumber +
                ", protocolVersion=" + protocolVersion +
                ", programVersion='" + programVersion + '\'' +
                ", networkLinkType=" + networkLinkType +
                ", simCardNumber='" + simCardNumber + '\'' +
                ", operatorType=" + operatorType +
                '}';
    }
}
