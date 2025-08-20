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
    /**
     * 桩编码 BCD 码 7 不足 7 位补 0
     */
    private String pileCode; // BCD 桩编码

    /**
     * 桩类型 BIN 码 1 0 表示直流桩，1 表示交流桩
     */
    private Integer pileType; // BIN 桩类型

    /**
     * 充电枪数量 BIN 码 1
     */
    private Integer gunNumber; // BIN 枪口数量

    /**
     * 通信协议版本 BIN 码 1 版本号乘 10，v1.0 表示 0x0A
     */
    private Integer protocolVersion; // BIN 通信协议版本

    /**
     * 程序版本 ASCII 码 8 不足 8 位补零
     */
    private String programVersion; // ASCII 程序版本号

    /**
     * 网络链接类型 BIN 码 1 0x00 SIM 卡 0x01 LAN0 x02 WAN 0x03 其他
     */
    private Integer networkLinkType; // BIN 网络链接类型

    /**
     * Sim 卡 BCD 码 10 不足 10 位补零，取不到置零
     */
    private String simCardNumber; // BCD SIM 卡号

    /**
     * 运营商 BIN 码 1 0x00 移动 0x02 电信 0x03 联通 0x04 其他
     */
    private Integer operatorType; // BIN 运营商类型
}
