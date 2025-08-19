package com.sailfish.gateway.protocol.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.experimental.Accessors;

@Data
@NoArgsConstructor
@Accessors(chain = true)
public class YunChargeMessage<T> {

    private byte startFlag = 0x68;
    private byte dataLength;
    private short sequenceNumber;
    private byte encryptFlag = 0x00;
    private byte frameType;
    private T body;
    private short crc;

    public YunChargeMessage(short sequenceNumber, byte frameType, T body) {
        this.sequenceNumber = sequenceNumber;
        this.frameType = frameType;
        this.body = body;
    }
}
