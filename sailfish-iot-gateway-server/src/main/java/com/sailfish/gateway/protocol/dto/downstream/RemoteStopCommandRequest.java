package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x36 远程停止充电指令
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteStopCommandRequest {

    /**
     * 桩编号 BCD 码 7 不足 7 位补 0
     */
    private String pileCode;

    /**
     * 枪号 BCD 码 1
     */
    private Integer gunNo;
}
