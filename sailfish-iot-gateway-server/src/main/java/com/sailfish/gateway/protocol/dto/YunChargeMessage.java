package com.sailfish.gateway.protocol.dto;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

import java.time.LocalDateTime;
import java.util.Objects;

/**
 * 云快充协议统一消息模型
 *
 * @param <T> 消息体类型
 * @author sailfish
 */
public class YunChargeMessage<T> {

    private byte startFlag;
    private byte dataLength;
    private short sequenceNumber;
    private byte encryptFlag;
    private byte frameType;
    private T body;
    private short crc;
    private LocalDateTime receiveTime;
    private LocalDateTime sendTime;

    public YunChargeMessage() {
    }

    public YunChargeMessage(byte startFlag, byte dataLength, short sequenceNumber, byte encryptFlag, byte frameType, T body, short crc) {
        this.startFlag = startFlag;
        this.dataLength = dataLength;
        this.sequenceNumber = sequenceNumber;
        this.encryptFlag = encryptFlag;
        this.frameType = frameType;
        this.body = body;
        this.crc = crc;
    }
    
    /**
     * 创建消息的静态工厂方法
     */
    public static <T> YunChargeMessage<T> create(byte frameType, short sequenceNumber, T body) {
        YunChargeMessage<T> message = new YunChargeMessage<>(
            (byte) 0x68,  // 固定起始标志
            (byte) 0,     // 数据长度，编码时计算
            sequenceNumber,
            (byte) 0x00,  // 固定加密标志
            frameType,
            body,
            (short) 0    // CRC，编码时计算
        );
        message.setSendTime(LocalDateTime.now());
        return message;
    }
    
    /**
     * 创建响应消息
     */
    public <R> YunChargeMessage<R> createResponse(byte responseFrameType, R responseBody) {
        YunChargeMessage<R> response = new YunChargeMessage<>(
            this.startFlag,
            (byte) 0,     // 数据长度，编码时计算
            this.sequenceNumber,  // 保持相同序列号
            this.encryptFlag,
            responseFrameType,
            responseBody,
            (short) 0    // CRC，编码时计算
        );
        response.setReceiveTime(this.receiveTime);
        response.setSendTime(LocalDateTime.now());
        return response;
    }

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

    public LocalDateTime getReceiveTime() {
        return receiveTime;
    }

    public void setReceiveTime(LocalDateTime receiveTime) {
        this.receiveTime = receiveTime;
    }

    public LocalDateTime getSendTime() {
        return sendTime;
    }

    public void setSendTime(LocalDateTime sendTime) {
        this.sendTime = sendTime;
    }

    private YunChargeCommand getCommandAnnotation() {
        if (body == null) {
            return null;
        }
        return body.getClass().getAnnotation(YunChargeCommand.class);
    }

    /**
     * 获取帧类型的十六进制表示
     */
    public String getFrameTypeHex() {
        return String.format("0x%02X", frameType & 0xFF);
    }
    
    /**
     * 判断是否为上行消息（设备发送给平台）
     */
    public boolean isUpstreamMessage() {
        YunChargeCommand command = getCommandAnnotation();
        if (command == null) {
            return false;
        }
        MessageDirection direction = command.direction();
        return direction == MessageDirection.UPSTREAM || direction == MessageDirection.UPSTREAM_REPLY;
    }
    
    /**
     * 判断是否为下行消息（平台发送给设备）
     */
    public boolean isDownstreamMessage() {
        YunChargeCommand command = getCommandAnnotation();
        if (command == null) {
            return false;
        }
        MessageDirection direction = command.direction();
        return direction == MessageDirection.DOWNSTREAM || direction == MessageDirection.DOWNSTREAM_REPLY;
    }
    
    /**
     * 判断是否需要回复
     */
    public boolean needsReply() {
        YunChargeCommand command = getCommandAnnotation();
        if (command == null) {
            return false;
        }
        return command.needReply();
    }
    
    @Override
    public String toString() {
        return "YunChargeMessage{" +
                "startFlag=" + String.format("0x%02X", startFlag & 0xFF) +
                ", dataLength=" + (dataLength & 0xFF) +
                ", sequenceNumber=" + (sequenceNumber & 0xFFFF) +
                ", encryptFlag=" + String.format("0x%02X", encryptFlag & 0xFF) +
                ", frameType=" + String.format("0x%02X", frameType & 0xFF) +
                ", body=" + body +
                ", crc=" + String.format("0x%04X", crc & 0xFFFF) +
                ", receiveTime=" + receiveTime +
                ", sendTime=" + sendTime +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        YunChargeMessage<?> that = (YunChargeMessage<?>) o;
        return startFlag == that.startFlag && dataLength == that.dataLength && sequenceNumber == that.sequenceNumber && encryptFlag == that.encryptFlag && frameType == that.frameType && crc == that.crc && Objects.equals(body, that.body) && Objects.equals(receiveTime, that.receiveTime) && Objects.equals(sendTime, that.sendTime);
    }

    @Override
    public int hashCode() {
        return Objects.hash(startFlag, dataLength, sequenceNumber, encryptFlag, frameType, body, crc, receiveTime, sendTime);
    }
}