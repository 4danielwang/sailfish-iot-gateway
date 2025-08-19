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

    private String transactionNo;
    private String pileCode;
    private byte gunNo;
    private byte status;
    private byte gunPosition;
    private byte gunPlug;
    private BigDecimal outputVoltage;
    private BigDecimal outputCurrent;
    private byte gunLineTemperature;
    private long gunLineCode;
    private byte soc;
    private byte batteryMaxTemperature;
    private int accumulatedChargingTime;
    private int remainingTime;
    private BigDecimal chargedEnergy;
    private BigDecimal lossChargedEnergy;
    private BigDecimal chargedAmount;
    private int hardwareFault;

    public OfflineMonitorDataRequest(String transactionNo, String pileCode, byte gunNo, byte status, byte gunPosition, byte gunPlug, BigDecimal outputVoltage, BigDecimal outputCurrent, byte gunLineTemperature, long gunLineCode, byte soc, byte batteryMaxTemperature, int accumulatedChargingTime, int remainingTime, BigDecimal chargedEnergy, BigDecimal lossChargedEnergy, BigDecimal chargedAmount, int hardwareFault) {
        this.transactionNo = transactionNo;
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.status = status;
        this.gunPosition = gunPosition;
        this.gunPlug = gunPlug;
        this.outputVoltage = outputVoltage;
        this.outputCurrent = outputCurrent;
        this.gunLineTemperature = gunLineTemperature;
        this.gunLineCode = gunLineCode;
        this.soc = soc;
        this.batteryMaxTemperature = batteryMaxTemperature;
        this.accumulatedChargingTime = accumulatedChargingTime;
        this.remainingTime = remainingTime;
        this.chargedEnergy = chargedEnergy;
        this.lossChargedEnergy = lossChargedEnergy;
        this.chargedAmount = chargedAmount;
        this.hardwareFault = hardwareFault;
    }
}
