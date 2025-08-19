package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

/**
 * 0x34 远程启动充电指令
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteStartCommand {

    private String transactionNo;
    private String pileCode;
    private byte gunNo;
    private String logicalCardNo;
    private long physicalCardNo;
    private BigDecimal accountBalance;

    public RemoteStartCommand(String transactionNo, String pileCode, byte gunNo, String logicalCardNo, long physicalCardNo, BigDecimal accountBalance) {
        this.transactionNo = transactionNo;
        this.pileCode = pileCode;
        this.gunNo = gunNo;
        this.logicalCardNo = logicalCardNo;
        this.physicalCardNo = physicalCardNo;
        this.accountBalance = accountBalance;
    }

}
