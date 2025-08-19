package com.sailfish.gateway.protocol.dto.downstream;

import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 0x94 远程升级
 *
 * @author sailfish
 */
@Data
@NoArgsConstructor
public class RemoteUpdate {

    private String pileCode;
    private byte pileType;
    private int pilePower;
    private String serverAddress;
    private int serverPort;
    private String username;
    private String password;
    private String filePath;
    private byte control;
    private byte downloadTimeout;

    public RemoteUpdate(String pileCode, byte pileType, int pilePower, String serverAddress, int serverPort, String username, String password, String filePath, byte control, byte downloadTimeout) {
        this.pileCode = pileCode;
        this.pileType = pileType;
        this.pilePower = pilePower;
        this.serverAddress = serverAddress;
        this.serverPort = serverPort;
        this.username = username;
        this.password = password;
        this.filePath = filePath;
        this.control = control;
        this.downloadTimeout = downloadTimeout;
    }
}
