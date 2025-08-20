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

    /**
     * 桩编号 BCD 码 7
     */
    private String pileCode;

    /**
     * 升级状态 BIN 码 1 0x00-成功 0x01-编号错误 0x02-程序与桩型号不符 0x03-下载更新文件超时
     */
    private Integer updateStatus;
}
