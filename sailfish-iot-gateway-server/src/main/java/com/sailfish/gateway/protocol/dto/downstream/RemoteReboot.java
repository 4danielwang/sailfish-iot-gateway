package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x92 远程重启
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteReboot {

    /**
     * 桩编号 BCD 码 7
     */
    private String pileCode;

    /**
     * 执行控制 BIN 码 1 0x01：立即执行 0x02：空闲执行
     */
    private Integer executeControl;
}
