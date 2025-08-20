package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x94 远程升级
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteUpdate {

    /**
     * 桩编号 BCD 码 7
     */
    private String pileCode;

    /**
     * 桩型号 BIN 码 1 0x01：直流 0x02：交流
     */
    private Integer pileType;

    /**
     * 桩功率 BIN 码 2 不足 2 位补零
     */
    private Integer pilePower;

    /**
     * 升级服务器地址 ASCII 码 16 不足 16 位补零
     */
    private String upgradeServerAddress;

    /**
     * 升级服务器端口 BIN 码 2 不足 2 位补零
     */
    private Integer upgradeServerPort;

    /**
     * 用户名 ASCII 码 16 不足 16 位补零
     */
    private String username;

    /**
     * 密码 ASCII 码 16 不足 16 位补零
     */
    private String password;

    /**
     * 文件路径 ASCII 码 32 不足 32 位补零，文件路径名由平台定义
     */
    private String filePath;

    /**
     * 执行控制 BIN 码 1 0x01：立即执行 0x02：空闲执行
     */
    private Integer executeControl;

    /**
     * 下载超时时间 BIN 码 1 单位：min
     */
    private Integer downloadTimeout;
}
