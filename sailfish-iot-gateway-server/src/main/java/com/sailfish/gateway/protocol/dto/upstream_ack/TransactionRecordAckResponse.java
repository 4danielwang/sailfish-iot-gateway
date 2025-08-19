package com.sailfish.gateway.protocol.dto.upstream_ack;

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
@AllArgsConstructor
public class TransactionRecordAckResponse {

    private String transactionNo;
    private byte ackResult;

}
