package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * 0x58 计费模型设置
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class BillingModelSetting {

    /**
     * 桩编号 BCD 码 7 不足 7 位补 0
     */
    private String pileCode;

    /**
     * 计费模型编码 BCD 码 2
     */
    private String billingModelNo;

    /**
     * 尖费电费费率 BIN 码 4 精确到五位小数
     */
    private BigDecimal tipElectricityRate;

    /**
     * 尖服务费费率 BIN 码 4 精确到五位小数
     */
    private BigDecimal tipServiceRate;

    /**
     * 峰电费费率 BIN 码 4 精确到五位小数
     */
    private BigDecimal peakElectricityRate;

    /**
     * 峰服务费费率 BIN 码 4 精确到五位小数
     */
    private BigDecimal peakServiceRate;

    /**
     * 平电费费率 BIN 码 4 精确到五位小数
     */
    private BigDecimal flatElectricityRate;

    /**
     * 平服务费费率 BIN 码 4 精确到五位小数
     */
    private BigDecimal flatServiceRate;

    /**
     * 谷电费费率 BIN 码 4 精确到五位小数
     */
    private BigDecimal valleyElectricityRate;

    /**
     * 谷服务费费率 BIN 码 4 精确到五位小数
     */
    private BigDecimal valleyServiceRate;

    /**
     * 计损比例 BIN 码 1
     */
    private Integer lossRatio;

    /**
     * 时段费率号 BIN 码 1 0：尖费率 1：峰费率 2：平费率 3：谷费率
     */
    private List<Integer> timeSlotRates;
}
