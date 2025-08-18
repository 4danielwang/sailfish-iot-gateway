package com.sailfish.gateway.protocol.dto.upstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 0x3B 交易记录
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x3B,
        direction = MessageDirection.UPSTREAM,
        description = "交易记录",
        needReply = true
)
public class TransactionRecord {

    private String transactionNo;
    private String pileCode;
    private byte gunNo;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
    private BigDecimal tipPrice;
    private BigDecimal tipEnergy;
    private BigDecimal lossTipEnergy;
    private BigDecimal tipAmount;
    private BigDecimal peakPrice;
    private BigDecimal peakEnergy;
    private BigDecimal lossPeakEnergy;
    private BigDecimal peakAmount;
    private BigDecimal flatPrice;
    private BigDecimal flatEnergy;
    private BigDecimal lossFlatEnergy;
    private BigDecimal flatAmount;
    private BigDecimal valleyPrice;
    private BigDecimal valleyEnergy;
    private BigDecimal lossValleyEnergy;
    private BigDecimal valleyAmount;
    private BigDecimal startMeterReading;
    private BigDecimal endMeterReading;
    private BigDecimal totalEnergy;
    private BigDecimal lossTotalEnergy;
    private BigDecimal totalAmount;
    private String vin;
    private byte transactionFlag;
    private LocalDateTime transactionTime;
    private byte stopReason;
    private long physicalCardNo;


    public TransactionRecord() {
    }

    public TransactionRecord(String transactionNo, String pileCode, byte gunNo, LocalDateTime startTime, LocalDateTime endTime, BigDecimal tipPrice, BigDecimal tipEnergy, BigDecimal lossTipEnergy, BigDecimal tipAmount, BigDecimal peakPrice, BigDecimal peakEnergy, BigDecimal lossPeakEnergy, BigDecimal peakAmount, BigDecimal flatPrice, BigDecimal flatEnergy, BigDecimal lossFlatEnergy, BigDecimal flatAmount, BigDecimal valleyPrice, BigDecimal valleyEnergy, BigDecimal lossValleyEnergy, BigDecimal valleyAmount, BigDecimal startMeterReading, BigDecimal endMeterReading, BigDecimal totalEnergy, BigDecimal lossTotalEnergy, BigDecimal totalAmount, String vin, byte transactionFlag, LocalDateTime transactionTime, byte stopReason, long physicalCardNo) {
        this.transactionNo = transactionNo;
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.startTime = startTime;
        this.endTime = endTime;
        this.tipPrice = tipPrice;
        this.tipEnergy = tipEnergy;
        this.lossTipEnergy = lossTipEnergy;
        this.tipAmount = tipAmount;
        this.peakPrice = peakPrice;
        this.peakEnergy = peakEnergy;
        this.lossPeakEnergy = lossPeakEnergy;
        this.peakAmount = peakAmount;
        this.flatPrice = flatPrice;
        this.flatEnergy = flatEnergy;
        this.lossFlatEnergy = lossFlatEnergy;
        this.flatAmount = flatAmount;
        this.valleyPrice = valleyPrice;
        this.valleyEnergy = valleyEnergy;
        this.lossValleyEnergy = lossValleyEnergy;
        this.valleyAmount = valleyAmount;
        this.startMeterReading = startMeterReading;
        this.endMeterReading = endMeterReading;
        this.totalEnergy = totalEnergy;
        this.lossTotalEnergy = lossTotalEnergy;
        this.totalAmount = totalAmount;
        this.vin = vin;
        this.transactionFlag = transactionFlag;
        this.transactionTime = transactionTime;
        this.stopReason = stopReason;
        this.physicalCardNo = physicalCardNo;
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

    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public BigDecimal getTipPrice() {
        return tipPrice;
    }

    public void setTipPrice(BigDecimal tipPrice) {
        this.tipPrice = tipPrice;
    }

    public BigDecimal getTipEnergy() {
        return tipEnergy;
    }

    public void setTipEnergy(BigDecimal tipEnergy) {
        this.tipEnergy = tipEnergy;
    }

    public BigDecimal getLossTipEnergy() {
        return lossTipEnergy;
    }

    public void setLossTipEnergy(BigDecimal lossTipEnergy) {
        this.lossTipEnergy = lossTipEnergy;
    }

    public BigDecimal getTipAmount() {
        return tipAmount;
    }

    public void setTipAmount(BigDecimal tipAmount) {
        this.tipAmount = tipAmount;
    }

    public BigDecimal getPeakPrice() {
        return peakPrice;
    }

    public void setPeakPrice(BigDecimal peakPrice) {
        this.peakPrice = peakPrice;
    }

    public BigDecimal getPeakEnergy() {
        return peakEnergy;
    }

    public void setPeakEnergy(BigDecimal peakEnergy) {
        this.peakEnergy = peakEnergy;
    }

    public BigDecimal getLossPeakEnergy() {
        return lossPeakEnergy;
    }

    public void setLossPeakEnergy(BigDecimal lossPeakEnergy) {
        this.lossPeakEnergy = lossPeakEnergy;
    }

    public BigDecimal getPeakAmount() {
        return peakAmount;
    }

    public void setPeakAmount(BigDecimal peakAmount) {
        this.peakAmount = peakAmount;
    }

    public BigDecimal getFlatPrice() {
        return flatPrice;
    }

    public void setFlatPrice(BigDecimal flatPrice) {
        this.flatPrice = flatPrice;
    }

    public BigDecimal getFlatEnergy() {
        return flatEnergy;
    }

    public void setFlatEnergy(BigDecimal flatEnergy) {
        this.flatEnergy = flatEnergy;
    }

    public BigDecimal getLossFlatEnergy() {
        return lossFlatEnergy;
    }

    public void setLossFlatEnergy(BigDecimal lossFlatEnergy) {
        this.lossFlatEnergy = lossFlatEnergy;
    }

    public BigDecimal getFlatAmount() {
        return flatAmount;
    }

    public void setFlatAmount(BigDecimal flatAmount) {
        this.flatAmount = flatAmount;
    }

    public BigDecimal getValleyPrice() {
        return valleyPrice;
    }

    public void setValleyPrice(BigDecimal valleyPrice) {
        this.valleyPrice = valleyPrice;
    }

    public BigDecimal getValleyEnergy() {
        return valleyEnergy;
    }

    public void setValleyEnergy(BigDecimal valleyEnergy) {
        this.valleyEnergy = valleyEnergy;
    }

    public BigDecimal getLossValleyEnergy() {
        return lossValleyEnergy;
    }

    public void setLossValleyEnergy(BigDecimal lossValleyEnergy) {
        this.lossValleyEnergy = lossValleyEnergy;
    }

    public BigDecimal getValleyAmount() {
        return valleyAmount;
    }

    public void setValleyAmount(BigDecimal valleyAmount) {
        this.valleyAmount = valleyAmount;
    }

    public BigDecimal getStartMeterReading() {
        return startMeterReading;
    }

    public void setStartMeterReading(BigDecimal startMeterReading) {
        this.startMeterReading = startMeterReading;
    }

    public BigDecimal getEndMeterReading() {
        return endMeterReading;
    }

    public void setEndMeterReading(BigDecimal endMeterReading) {
        this.endMeterReading = endMeterReading;
    }

    public BigDecimal getTotalEnergy() {
        return totalEnergy;
    }

    public void setTotalEnergy(BigDecimal totalEnergy) {
        this.totalEnergy = totalEnergy;
    }

    public BigDecimal getLossTotalEnergy() {
        return lossTotalEnergy;
    }

    public void setLossTotalEnergy(BigDecimal lossTotalEnergy) {
        this.lossTotalEnergy = lossTotalEnergy;
    }

    public BigDecimal getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(BigDecimal totalAmount) {
        this.totalAmount = totalAmount;
    }

    public String getVin() {
        return vin;
    }

    public void setVin(String vin) {
        this.vin = vin;
    }

    public byte getTransactionFlag() {
        return transactionFlag;
    }

    public void setTransactionFlag(byte transactionFlag) {
        this.transactionFlag = transactionFlag;
    }

    public LocalDateTime getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(LocalDateTime transactionTime) {
        this.transactionTime = transactionTime;
    }

    public byte getStopReason() {
        return stopReason;
    }

    public void setStopReason(byte stopReason) {
        this.stopReason = stopReason;
    }

    public long getPhysicalCardNo() {
        return physicalCardNo;
    }

    public void setPhysicalCardNo(long physicalCardNo) {
        this.physicalCardNo = physicalCardNo;
    }

    @Override
    public String toString() {
        return "TransactionRecord{" +
                "transactionNo='" + transactionNo + '\'' +
                ", pileCode='" + pileCode + '\'' +
                ", gunNo=" + gunNo +
                ", startTime=" + startTime +
                ", endTime=" + endTime +
                ", tipPrice=" + tipPrice +
                ", tipEnergy=" + tipEnergy +
                ", lossTipEnergy=" + lossTipEnergy +
                ", tipAmount=" + tipAmount +
                ", peakPrice=" + peakPrice +
                ", peakEnergy=" + peakEnergy +
                ", lossPeakEnergy=" + lossPeakEnergy +
                ", peakAmount=" + peakAmount +
                ", flatPrice=" + flatPrice +
                ", flatEnergy=" + flatEnergy +
                ", lossFlatEnergy=" + lossFlatEnergy +
                ", flatAmount=" + flatAmount +
                ", valleyPrice=" + valleyPrice +
                ", valleyEnergy=" + valleyEnergy +
                ", lossValleyEnergy=" + lossValleyEnergy +
                ", valleyAmount=" + valleyAmount +
                ", startMeterReading=" + startMeterReading +
                ", endMeterReading=" + endMeterReading +
                ", totalEnergy=" + totalEnergy +
                ", lossTotalEnergy=" + lossTotalEnergy +
                ", totalAmount=" + totalAmount +
                ", vin='" + vin + '\'' +
                ", transactionFlag=" + transactionFlag +
                ", transactionTime=" + transactionTime +
                ", stopReason=" + stopReason +
                ", physicalCardNo=" + physicalCardNo +
                '}';
    }
}
