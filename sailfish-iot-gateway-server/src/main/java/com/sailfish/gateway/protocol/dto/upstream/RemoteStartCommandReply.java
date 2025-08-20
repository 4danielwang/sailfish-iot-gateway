package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x33 远程启动充电指令应答
 * @author sailfish
 *
 **/
@Data
@NoArgsConstructor
public class RemoteStartCommandReply {

    /**
     * 交易流水号 BCD码 16字节
     */
    private String transactionNo;
    
    /**
     * 桩编号 BCD码 7字节 不足7位补0
     */
    private String pileCode;
    
    /**
     * 枪号 BCD码 1字节
     */
    private Integer gunNo;
    
    /**
     * 启动结果 BCD码 1字节
     * 0x00 失败
     * 0x01 成功
     */
    private Integer startResult;
    
    /**
     * 失败原因 BIN码 1字节
     * 0x00 无
     * 0x01 设备编号不匹配
     * 0x02 枪已在充电
     * 0x03 设备故障
     * 0x04 设备离线
     * 0x05 未插枪
     */
    private Integer failureReason;
}
