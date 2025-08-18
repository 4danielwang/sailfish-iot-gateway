package com.sailfish.gateway.protocol.dto.upstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

import java.math.BigDecimal;

/**
 * 0x13 离线监控数据上报
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x13,
        direction = MessageDirection.UPSTREAM,
        description = "离线监控数据上报"
)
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

    public OfflineMonitorDataRequest() {
    }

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

    // Getters and Setters

    public String getTransactionNo() {
        return transactionNo;
    }

    public void setTransactionNo(String transactionNo) {
        this.transactionNo = transactionNo;
    }

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public byte getGunNo() {
        return gunNo;
    }

    public void setGunNo(byte gunNo) {
        this.gunNo = gunNo;
    }

    public byte getStatus() {
        return status;
    }

    public void setStatus(byte status) {
        this.status = status;
    }

    public byte getGunPosition() {
        return gunPosition;
    }

    public void setGunPosition(byte gunPosition) {
        this.gunPosition = gunPosition;
    }

    public byte getGunPlug() {
        return gunPlug;
    }

    public void setGunPlug(byte gunPlug) {
        this.gunPlug = gunPlug;
    }

    public BigDecimal getOutputVoltage() {
        return outputVoltage;
    }

    public void setOutputVoltage(BigDecimal outputVoltage) {
        this.outputVoltage = outputVoltage;
    }

    public BigDecimal getOutputCurrent() {
        return outputCurrent;
    }

    public void setOutputCurrent(BigDecimal outputCurrent) {
        this.outputCurrent = outputCurrent;
    }

    public byte getGunLineTemperature() {
        return gunLineTemperature;
    }

    public void setGunLineTemperature(byte gunLineTemperature) {
        this.gunLineTemperature = gunLineTemperature;
    }

    public long getGunLineCode() {
        return gunLineCode;
    }

    public void setGunLineCode(long gunLineCode) {
        this.gunLineCode = gunLineCode;
    }

    public byte getSoc() {
        return soc;
    }

    public void setSoc(byte soc) {
        this.soc = soc;
    }

    public byte getBatteryMaxTemperature() {
        return batteryMaxTemperature;
    }

    public void setBatteryMaxTemperature(byte batteryMaxTemperature) {
        this.batteryMaxTemperature = batteryMaxTemperature;
    }

    public int getAccumulatedChargingTime() {
        return accumulatedChargingTime;
    }

    public void setAccumulatedChargingTime(int accumulatedChargingTime) {
        this.accumulatedChargingTime = accumulatedChargingTime;
    }

    public int getRemainingTime() {
        return remainingTime;
    }

    public void setRemainingTime(int remainingTime) {
        this.remainingTime = remainingTime;
    }

    public BigDecimal getChargedEnergy() {
        return chargedEnergy;
    }

    public void setChargedEnergy(BigDecimal chargedEnergy) {
        this.chargedEnergy = chargedEnergy;
    }

    public BigDecimal getLossChargedEnergy() {
        return lossChargedEnergy;
    }

    public void setLossChargedEnergy(BigDecimal lossChargedEnergy) {
        this.lossChargedEnergy = lossChargedEnergy;
    }

    public BigDecimal getChargedAmount() {
        return chargedAmount;
    }

    public void setChargedAmount(BigDecimal chargedAmount) {
        this.chargedAmount = chargedAmount;
    }

    public int getHardwareFault() {
        return hardwareFault;
    }

    public void setHardwareFault(int hardwareFault) {
        this.hardwareFault = hardwareFault;
    }

    @Override
    public String toString() {
        return "OfflineMonitorDataRequest{" +
                "transactionNo='" + transactionNo + '\'' +
                ", pileCode='" + pileCode + '\'' +
                ", gunNo=" + gunNo +
                ", status=" + status +
                ", gunPosition=" + gunPosition +
                ", gunPlug=" + gunPlug +
                ", outputVoltage=" + outputVoltage +
                ", outputCurrent=" + outputCurrent +
                ", gunLineTemperature=" + gunLineTemperature +
                ", gunLineCode=" + gunLineCode +
                ", soc=" + soc +
                ", batteryMaxTemperature=" + batteryMaxTemperature +
                ", accumulatedChargingTime=" + accumulatedChargingTime +
                ", remainingTime=" + remainingTime +
                ", chargedEnergy=" + chargedEnergy +
                ", lossChargedEnergy=" + lossChargedEnergy +
                ", chargedAmount=" + chargedAmount +
                ", hardwareFault=" + hardwareFault +
                '}';
    }
}
