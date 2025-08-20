package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x35 远程停止充电指令应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteStopCommandReply {

    /**
     * 桩编号 BCD 码 7 不足 7 位补 0
     */
    private String pileCode;

    /**
     * 枪号 BCD 码 1
     */
    private Integer gunNo;

    /**
     * 停止结果 BCD 码 1 0x00 失败 0x01 成功
     */
    private Integer stopResult;

    /**
     * 失败原因 BIN 码 1 0x00 无 0x01 设备编号不匹配 0x02 枪未处于充电状态 0x03 其他
     */
    private Integer failureReason;
}
