package com.sailfish.gateway.protocol.dto.upstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x93 远程升级应答
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteUpdateReply {

    private String pileCode;
    private byte updateStatus;

    public RemoteUpdateReply(String pileCode, byte updateStatus) {
        this.pileCode = pileCode;
        this.updateStatus = updateStatus;
    }
}
