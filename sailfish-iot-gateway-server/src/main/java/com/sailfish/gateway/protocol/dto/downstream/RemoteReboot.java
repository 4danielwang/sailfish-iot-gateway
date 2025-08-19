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

    private String pileCode;
    private byte control;

    public RemoteReboot(String pileCode, byte control) {
        this.pileCode = pileCode;
        this.control = control;
    }
}
