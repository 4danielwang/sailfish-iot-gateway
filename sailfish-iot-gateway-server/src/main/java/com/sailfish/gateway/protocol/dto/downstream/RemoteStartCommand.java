package com.sailfish.gateway.protocol.dto.downstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

import java.math.BigDecimal;

/**
 * 0x34 远程启动充电指令
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = 0x34,
        direction = MessageDirection.DOWNSTREAM,
        description = "远程启动充电指令",
        needReply = true
)
public class RemoteStartCommand {

    private String transactionNo;
    private String pileCode;
    private byte gunNo;
    private String logicalCardNo;
    private long physicalCardNo;
    private BigDecimal accountBalance;

    public RemoteStartCommand() {
    }

    public RemoteStartCommand(String transactionNo, String pileCode, byte gunNo, String logicalCardNo, long physicalCardNo, BigDecimal accountBalance) {
        this.transactionNo = transactionNo;
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.logicalCardNo = logicalCardNo;
        this.physicalCardNo = physicalCardNo;
        this.accountBalance = accountBalance;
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

    public String getLogicalCardNo() {
        return logicalCardNo;
    }

    public void setLogicalCardNo(String logicalCardNo) {
        this.logicalCardNo = logicalCardNo;
    }

    public long getPhysicalCardNo() {
        return physicalCardNo;
    }

    public void setPhysicalCardNo(long physicalCardNo) {
        this.physicalCardNo = physicalCardNo;
    }

    public BigDecimal getAccountBalance() {
        return accountBalance;
    }

    public void setAccountBalance(BigDecimal accountBalance) {
        this.accountBalance = accountBalance;
    }

    @Override
    public String toString() {
        return "RemoteStartCommand{" +
                "transactionNo='" + transactionNo + '\'' +
                ", pileCode='" + pileCode + '\'' +
                ", gunNo=" + gunNo +
                ", logicalCardNo='" + logicalCardNo + '\'' +
                ", physicalCardNo=" + physicalCardNo +
                ", accountBalance=" + accountBalance +
                '}';
    }
}
