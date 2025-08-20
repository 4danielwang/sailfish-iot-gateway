package com.sailfish.gateway.protocol.dto.downstream;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x40 交易记录确认
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class TransactionRecordAckResponse {

    /**
     * 交易流水号 BCD 码 16
     */
    private String transactionNo;

    /**
     * 确认结果 BIN 码 1 0x00 上传成功 0x01 非法账单
     */
    private Integer result;
}
