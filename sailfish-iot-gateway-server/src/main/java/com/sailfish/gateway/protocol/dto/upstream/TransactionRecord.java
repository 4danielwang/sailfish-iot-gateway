package com.sailfish.gateway.protocol.dto.upstream;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 0x3B 交易记录
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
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
}
