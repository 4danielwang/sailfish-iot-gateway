package com.sailfish.gateway.protocol.dto.upstream;


import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x91 远程重启应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteRebootReply {

    private String pileCode;
    private byte result;

    public RemoteRebootReply(String pileCode, byte result) {
        this.pileCode = pileCode;
        this.result = result;
    }
}
