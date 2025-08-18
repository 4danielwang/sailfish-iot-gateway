package com.sailfish.gateway.protocol.dto.downstream_ack;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x40 交易记录确认
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x40,
        direction = MessageDirection.DOWNSTREAM_REPLY,
        description = "交易记录确认"
)
public class TransactionRecordAckResponse {

    private String transactionNo;
    private byte ackResult;

    public TransactionRecordAckResponse() {
    }

    public TransactionRecordAckResponse(String transactionNo, byte ackResult) {
        this.transactionNo = transactionNo;
        this.ackResult = ackResult;
    }

    // Getters and Setters

    public String getTransactionNo() {
        return transactionNo;
    }

    public void setTransactionNo(String transactionNo) {
        this.transactionNo = transactionNo;
    }

    public byte getAckResult() {
        return ackResult;
    }

    public void setAckResult(byte ackResult) {
        this.ackResult = ackResult;
    }

    @Override
    public String toString() {
        return "TransactionRecordAckResponse{" +
                "transactionNo='" + transactionNo + '\'' +
                ", ackResult=" + ackResult +
                '}';
    }
}
