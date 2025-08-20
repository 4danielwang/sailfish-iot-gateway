package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;

/**
 * 0x0A 计费模型应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class BillingModelResponse {

    /**
     * 桩编号 BCD 码 7 不足 7 位补 0
     */
    private String pileCode;

    /**
     * 计费模型编号 BCD 码 2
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
     * 时段费率号 BIN 码 1 0x00：尖费率 0x01：峰费率 0x02：平费率 0x03：谷费率
     */
    private List<Integer> timeSlotRates;
}
