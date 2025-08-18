package com.sailfish.gateway.protocol.dto.downstream;

/**
 * 0x92 远程重启
 *
 * @author sailfish
 */
public class RemoteReboot {

    private String pileCode;
    private byte control;

    public RemoteReboot() {
    }

    public RemoteReboot(String pileCode, byte control) {
        this.pileCode = pileCode;
        this.control = control;
    }

    // Getters and Setters

    public String getPileCode() {
        return pileCode;
    }

    public void setPileCode(String pileCode) {
        this.pileCode = pileCode;
    }

    public byte getControl() {
        return control;
    }

    public void setControl(byte control) {
        this.control = control;
    }

    @Override
    public String toString() {
        return "RemoteReboot{" +
                "pileCode='" + pileCode + '\'' +
                ", control=" + control +
                '}';
    }
}
