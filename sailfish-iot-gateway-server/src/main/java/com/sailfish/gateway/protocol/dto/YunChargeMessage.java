package com.sailfish.gateway.protocol.dto;

public class YunChargeMessage<T> {

    private byte startFlag = 0x68;
    private byte dataLength;
    private short sequenceNumber;
    private byte encryptFlag = 0x00;
    private byte frameType;
    private T body;
    private short crc;

    public YunChargeMessage() {
    }

    public YunChargeMessage(short sequenceNumber, byte frameType, T body) {
        this.sequenceNumber = sequenceNumber;
        this.frameType = frameType;
        this.body = body;
    }

    // Getters and Setters

    public byte getStartFlag() {
        return startFlag;
    }

    public void setStartFlag(byte startFlag) {
        this.startFlag = startFlag;
    }

    public byte getDataLength() {
        return dataLength;
    }

    public void setDataLength(byte dataLength) {
        this.dataLength = dataLength;
    }

    public short getSequenceNumber() {
        return sequenceNumber;
    }

    public void setSequenceNumber(short sequenceNumber) {
        this.sequenceNumber = sequenceNumber;
    }

    public byte getEncryptFlag() {
        return encryptFlag;
    }

    public void setEncryptFlag(byte encryptFlag) {
        this.encryptFlag = encryptFlag;
    }

    public byte getFrameType() {
        return frameType;
    }

    public void setFrameType(byte frameType) {
        this.frameType = frameType;
    }

    public T getBody() {
        return body;
    }

    public void setBody(T body) {
        this.body = body;
    }

    public short getCrc() {
        return crc;
    }

    public void setCrc(short crc) {
        this.crc = crc;
    }

    @Override
    public String toString() {
        return "YunChargeMessage{" +
                "startFlag=" + startFlag +
                ", dataLength=" + dataLength +
                ", sequenceNumber=" + sequenceNumber +
                ", encryptFlag=" + encryptFlag +
                ", frameType=" + frameType +
                ", body=" + body +
                ", crc=" + crc +
                '}';
    }
}