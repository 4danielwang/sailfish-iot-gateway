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

    public BillingModelResponse(String pileCode, String billingModelNo, BigDecimal tipElectricityRate, BigDecimal tipServiceRate, BigDecimal peakElectricityRate, BigDecimal peakServiceRate, BigDecimal flatElectricityRate, BigDecimal flatServiceRate, BigDecimal valleyElectricityRate, BigDecimal valleyServiceRate, byte lossRatio, List<Byte> timeSlotRates) {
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
}
