package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 0x34 远程启动充电指令
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteStartCommand {

    /**
     * 交易流水号 BCD 码 16
     */
    private String transactionNo;

    /**
     * 桩编号 BCD 码 7 不足 7 位补 0
     */
    private String pileCode;

    /**
     * 枪号 BCD 码 1
     */
    private Integer gunNo;

    /**
     * 逻辑卡号 BCD 码 8 显示在屏幕上，不足补零,逻辑卡号为卡面印刷卡号
     */
    private String logicalCardNo;

    /**
     * 物理卡号 BIN 码 8 不足补零，桩与平台交互需使用的物理卡号
     */
    private String physicalCardNo;

    /**
     * 账户余额 BIN 码 4 保留到小数点两位
     */
    private BigDecimal accountBalance;
}
