package com.sailfish.gateway.protocol.dto.downstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

import java.math.BigDecimal;
import java.util.List;

/**
 * 0x58 计费模型设置
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x58,
        direction = MessageDirection.DOWNSTREAM,
        description = "计费模型设置",
        needReply = true
)
public class BillingModelSetting {

    private String pileCode;
    private String billingModelNo;
    private BigDecimal tipElectricityRate;
    private BigDecimal tipServiceRate;
    private BigDecimal peakElectricityRate;
    private BigDecimal peakServiceRate;
    private BigDecimal flatElectricityRate;
    private BigDecimal flatServiceRate;
    private BigDecimal valleyElectricityRate;
    private BigDecimal valleyServiceRate;
    private byte lossRatio;
    private List<Byte> timeSlotRates;

    public BillingModelSetting() {
    }

    public BillingModelSetting(String pileCode, String billingModelNo, BigDecimal tipElectricityRate, BigDecimal tipServiceRate, BigDecimal peakElectricityRate, BigDecimal peakServiceRate, BigDecimal flatElectricityRate, BigDecimal flatServiceRate, BigDecimal valleyElectricityRate, BigDecimal valleyServiceRate, byte lossRatio, List<Byte> timeSlotRates) {
        this.pileCode = pileCode;
        this.billingModelNo = billingModelNo;
        this.tipElectricityRate = tipElectricityRate;
        this.tipServiceRate = tipServiceRate;
        this.peakElectricityRate = peakElectricityRate;
        this.peakServiceRate = peakServiceRate;
        this.flatElectricityRate = flatElectricityRate;
        this.flatServiceRate = flatServiceRate;
        this.valleyElectricityRate = valleyElectricityRate;
        this.valleyServiceRate = valleyServiceRate;
        this.lossRatio = lossRatio;
        this.timeSlotRates = timeSlotRates;
    }

    // Getters and Setters

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public String getBillingModelNo() {
        return billingModelNo;
    }

    public void setBillingModelNo(String billingModelNo) {
        this.billingModelNo = billingModelNo;
    }

    public BigDecimal getTipElectricityRate() {
        return tipElectricityRate;
    }

    public void setTipElectricityRate(BigDecimal tipElectricityRate) {
        this.tipElectricityRate = tipElectricityRate;
    }

    public BigDecimal getTipServiceRate() {
        return tipServiceRate;
    }

    public void setTipServiceRate(BigDecimal tipServiceRate) {
        this.tipServiceRate = tipServiceRate;
    }

    public BigDecimal getPeakElectricityRate() {
        return peakElectricityRate;
    }

    public void setPeakElectricityRate(BigDecimal peakElectricityRate) {
        this.peakElectricityRate = peakElectricityRate;
    }

    public BigDecimal getPeakServiceRate() {
        return peakServiceRate;
    }

    public void setPeakServiceRate(BigDecimal peakServiceRate) {
        this.peakServiceRate = peakServiceRate;
    }

    public BigDecimal getFlatElectricityRate() {
        return flatElectricityRate;
    }

    public void setFlatElectricityRate(BigDecimal flatElectricityRate) {
        this.flatElectricityRate = flatElectricityRate;
    }

    public BigDecimal getFlatServiceRate() {
        return flatServiceRate;
    }

    public void setFlatServiceRate(BigDecimal flatServiceRate) {
        this.flatServiceRate = flatServiceRate;
    }

    public BigDecimal getValleyElectricityRate() {
        return valleyElectricityRate;
    }

    public void setValleyElectricityRate(BigDecimal valleyElectricityRate) {
        this.valleyElectricityRate = valleyElectricityRate;
    }

    public BigDecimal getValleyServiceRate() {
        return valleyServiceRate;
    }

    public void setValleyServiceRate(BigDecimal valleyServiceRate) {
        this.valleyServiceRate = valleyServiceRate;
    }

    public byte getLossRatio() {
        return lossRatio;
    }

    public void setLossRatio(byte lossRatio) {
        this.lossRatio = lossRatio;
    }

    public List<Byte> getTimeSlotRates() {
        return timeSlotRates;
    }

    public void setTimeSlotRates(List<Byte> timeSlotRates) {
        this.timeSlotRates = timeSlotRates;
    }

    @Override
    public String toString() {
        return "BillingModelSetting{" +
                "pileCode='" + pileCode + '\'' +
                ", billingModelNo='" + billingModelNo + '\'' +
                ", tipElectricityRate=" + tipElectricityRate +
                ", tipServiceRate=" + tipServiceRate +
                ", peakElectricityRate=" + peakElectricityRate +
                ", peakServiceRate=" + peakServiceRate +
                ", flatElectricityRate=" + flatElectricityRate +
                ", flatServiceRate=" + flatServiceRate +
                ", valleyElectricityRate=" + valleyElectricityRate +
                ", valleyServiceRate=" + valleyServiceRate +
                ", lossRatio=" + lossRatio +
                ", timeSlotRates=" + timeSlotRates +
                '}';
    }
}
