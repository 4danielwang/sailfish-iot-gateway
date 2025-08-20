package com.sailfish.gateway.protocol.dto.downstream;


import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x04 心跳应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class HeartbeatResponse {

    /**
     * 桩编码 BCD 码 7 不足 7 位补 0
     */
    private String pileCode;

    /**
     * 枪号 BCD 码 1
     */
    private Integer gunNo;

    /**
     * 心跳应答 BIN 码 1 置 0
     */
    private Integer heartbeatAck;

}
