package com.sailfish.gateway.dubbo.dto;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 远程启动充电请求 DTO
 *
 * @author sailfish
 * @date 2024/7/3 14:00
 */
public class RemoteStartChargeRequest implements Serializable {

    private static final long serialVersionUID = 1L;

    /**
     * 桩编号
     */
    private String deviceId;

    /**
     * 枪号
     */
    private int gunNo;

    /**
     * 交易流水号
     */
    private String transactionNo;

    /**
     * 逻辑卡号
     */
    private String logicCardNo;

    /**
     * 物理卡号
     */
    private String physicalCardNo;

    /**
     * 账户余额
     */
    private BigDecimal balance;

    // Getters and Setters

    public String getDeviceId() {
        return deviceId;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public int getGunNo() {
        return gunNo;
    }

    public void setGunNo(int gunNo) {
        this.gunNo = gunNo;
    }

    public String getTransactionNo() {
        return transactionNo;
    }

    public void setTransactionNo(String transactionNo) {
        this.transactionNo = transactionNo;
    }

    public String getLogicCardNo() {
        return logicCardNo;
    }

    public void setLogicCardNo(String logicCardNo) {
        this.logicCardNo = logicCardNo;
    }

    public String getPhysicalCardNo() {
        return physicalCardNo;
    }

    public void setPhysicalCardNo(String physicalCardNo) {
        this.physicalCardNo = physicalCardNo;
    }

    public BigDecimal getBalance() {
        return balance;
    }

    public void setBalance(BigDecimal balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "RemoteStartChargeRequest{" +
                "deviceId='" + deviceId + '\'' +
                ", gunNo=" + gunNo +
                ", transactionNo='" + transactionNo + '\'' +
                ", logicCardNo='" + logicCardNo + '\'' +
                ", physicalCardNo='" + physicalCardNo + '\'' +
                ", balance=" + balance +
                '}';
    }
}
