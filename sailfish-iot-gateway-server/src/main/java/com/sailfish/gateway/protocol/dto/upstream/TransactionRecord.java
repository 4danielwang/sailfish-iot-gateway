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
public class TransactionRecord {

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
     * 开始时间 BIN 7 CP56Time2a 格式
     */
    private LocalDateTime startTime;

    /**
     * 结束时间 BIN 7 CP56Time2a 格式
     */
    private LocalDateTime endTime;

    /**
     * 尖单价 BIN 4 精确到小数点后四位
     */
    private BigDecimal tipPrice;

    /**
     * 尖电量 BIN 4 精确到小数点后四位
     */
    private BigDecimal tipEnergy;

    /**
     * 计损尖电量 BIN 4 精确到小数点后四位
     */
    private BigDecimal lossTipEnergy;

    /**
     * 尖金额 BIN 4 精确到小数点后四位
     */
    private BigDecimal tipAmount;

    /**
     * 峰单价 BIN 4 精确到小数点后五位
     */
    private BigDecimal peakPrice;

    /**
     * 峰电量 BIN 4 精确到小数点后四位
     */
    private BigDecimal peakEnergy;

    /**
     * 计损峰电量 BIN 4 精确到小数点后四位
     */
    private BigDecimal lossPeakEnergy;

    /**
     * 峰金额 BIN 4 精确到小数点后四位
     */
    private BigDecimal peakAmount;

    /**
     * 平单价 BIN 4 精确到小数点后五位
     */
    private BigDecimal flatPrice;

    /**
     * 平电量 BIN 4 精确到小数点后四位
     */
    private BigDecimal flatEnergy;

    /**
     * 计损平电量 BIN 4 精确到小数点后四位
     */
    private BigDecimal lossFlatEnergy;

    /**
     * 平金额 BIN 4 精确到小数点后四位
     */
    private BigDecimal flatAmount;

    /**
     * 谷单价 BIN 4 精确到小数点后四位
     */
    private BigDecimal valleyPrice;

    /**
     * 谷电量 BIN 4 精确到小数点后四位
     */
    private BigDecimal valleyEnergy;

    /**
     * 计损谷电量 BIN 4 精确到小数点后四位
     */
    private BigDecimal lossValleyEnergy;

    /**
     * 谷金额 BIN 4 精确到小数点后四位
     */
    private BigDecimal valleyAmount;

    /**
     * 电表总起值 BIN 4 精确到小数点后四位
     */
    private BigDecimal meterStartValue;

    /**
     * 电表总止值 BIN 4 精确到小数点后四位
     */
    private BigDecimal meterEndValue;

    /**
     * 总电量 BIN 4 精确到小数点后四位
     */
    private BigDecimal totalEnergy;

    /**
     * 计损总电量 BIN 4 精确到小数点后四位
     */
    private BigDecimal lossTotalEnergy;

    /**
     * 消费金额 BIN 4 精确到小数点后四位
     */
    private BigDecimal totalAmount;

    /**
     * 电动汽车唯一标识 ASCII 17 VIN 码
     */
    private String vinCode;

    /**
     * 交易标识 BIN 1 0x01：app 启动 0x02：卡启动 0x04：离线卡启动 0x05: vin 码启动充电
     */
    private Integer transactionFlag;

    /**
     * 交易日期、时间 BIN 7 CP56Time2a 格式
     */
    private LocalDateTime transactionTime;

    /**
     * 停止原因 BIN 1
     */
    private Integer stopReason;

    /**
     * 物理卡号 BIN 码 8 不足 8 位补 0
     */
    private String physicalCardNo;
}
