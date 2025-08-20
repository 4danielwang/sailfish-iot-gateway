package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 0x13 离线监控数据上报
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class OfflineMonitorDataRequest {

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
     * 状态 BIN 码 1 0x00：离线 0x01：故障 0x02：空闲 0x03：充电
     */
    private Integer status;

    /**
     * 枪是否归位 BIN 码 1 0x00 否 0x01 是 0x02 未知
     */
    private Integer gunIsInPlace;

    /**
     * 是否插枪 BIN 码 1 0x00 否 0x01 是
     */
    private Integer gunIsPlugged;

    /**
     * 输出电压 BIN 码 2 精确到小数点后一位
     */
    private BigDecimal outputVoltage;

    /**
     * 输出电流 BIN 码 2 精确到小数点后一位
     */
    private BigDecimal outputCurrent;

    /**
     * 枪线温度 BIN 码 1 整形，偏移量-50
     */
    private Integer gunTemperature;

    /**
     * 枪线编码 BIN 码 8 没有置零
     */
    private String gunCode;

    /**
     * SOC BIN 码 1
     */
    private Integer soc;

    /**
     * 电池组最高温度 BIN 码 1 整形，偏移量-50 ºC
     */
    private Integer batteryMaxTemperature;

    /**
     * 累计充电时间 BIN 码 2 单位：min
     */
    private Integer chargingTime;

    /**
     * 剩余时间 BIN 码 2 单位：min
     */
    private Integer remainingTime;

    /**
     * 充电度数 BIN 码 4 精确到小数点后四位
     */
    private BigDecimal chargingEnergy;

    /**
     * 计损充电度数 BIN 码 4 精确到小数点后四位
     */
    private BigDecimal lossChargingEnergy;

    /**
     * 已充金额 BIN 码 4 精确到小数点后四位
     */
    private BigDecimal chargedAmount;

    /**
     * 硬件故障 BIN 码 2
     */
    private Integer hardwareFault;
}
