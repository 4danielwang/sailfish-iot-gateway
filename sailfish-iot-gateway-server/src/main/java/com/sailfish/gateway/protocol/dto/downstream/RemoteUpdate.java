package com.sailfish.gateway.protocol.dto.downstream;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 0x94 远程升级
 *
 * @author sailfish
 */
@YunChargeCommand(
        frameType = (byte) 0x94,
        direction = MessageDirection.DOWNSTREAM,
        description = "远程升级",
        needReply = true
)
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

    public RemoteUpdate() {
    }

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

    // Getters and Setters

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public byte getPileType() {
        return pileType;
    }

    public void setPileType(byte pileType) {
        this.pileType = pileType;
    }

    public int getPilePower() {
        return pilePower;
    }

    public void setPilePower(int pilePower) {
        this.pilePower = pilePower;
    }

    public String getServerAddress() {
        return serverAddress;
    }

    public void setServerAddress(String serverAddress) {
        this.serverAddress = serverAddress;
    }

    public int getServerPort() {
        return serverPort;
    }

    public void setServerPort(int serverPort) {
        this.serverPort = serverPort;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }

    public byte getControl() {
        return control;
    }

    public void setControl(byte control) {
        this.control = control;
    }

    public byte getDownloadTimeout() {
        return downloadTimeout;
    }

    public void setDownloadTimeout(byte downloadTimeout) {
        this.downloadTimeout = downloadTimeout;
    }

    @Override
    public String toString() {
        return "RemoteUpdate{" +
                "pileCode='" + pileCode + '\'' +
                ", pileType=" + pileType +
                ", pilePower=" + pilePower +
                ", serverAddress='" + serverAddress + '\'' +
                ", serverPort=" + serverPort +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                ", filePath='" + filePath + '\'' +
                ", control=" + control +
                ", downloadTimeout=" + downloadTimeout +
                '}';
    }
}
