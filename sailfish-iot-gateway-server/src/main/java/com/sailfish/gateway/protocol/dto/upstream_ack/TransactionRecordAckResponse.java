package com.sailfish.gateway.protocol.dto.upstream_ack;


/**
 * 0x40 交易记录确认
 *
 * @author sailfish
 */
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
