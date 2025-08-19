package com.sailfish.gateway.protocol.handler;

import com.sailfish.gateway.common.Constants;
import com.sailfish.gateway.common.utils.CrcUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.codec.IMessageEncoder;
import com.sailfish.gateway.protocol.codec.MessageBodyCodecFactory;
import com.sailfish.gateway.protocol.dto.YunChargeMessage;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.ByteToMessageCodec;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Arrays;

@Component
public class YunChargeMessageCodec extends ByteToMessageCodec<YunChargeMessage<?>> {

    private static final Logger log = LoggerFactory.getLogger(YunChargeMessageCodec.class);

    @Autowired
    private MessageBodyCodecFactory codecFactory;

    @Override
    protected void encode(ChannelHandlerContext ctx, YunChargeMessage<?> msg, ByteBuf out) throws Exception {
        IMessageEncoder codec = codecFactory.getEncoder(msg.getFrameType());
        if (codec == null) {
            log.error("Unknown frameType for encoding: {}", msg.getFrameType());
            return;
        }

        ByteBuf bodyBuffer = codec.encode(msg.getBody());
        // dataLength = 序列号(2) + 加密标志(1) + 帧类型(1) + 消息体(N)
        byte dataLength = (byte) (4 + bodyBuffer.readableBytes());
        msg.setDataLength(dataLength);

        ByteBuf forCrc = ctx.alloc().buffer(dataLength);
        try {
            forCrc.writeShort(msg.getSequenceNumber());
            forCrc.writeByte(msg.getEncryptFlag());
            forCrc.writeByte(msg.getFrameType());
            forCrc.writeBytes(bodyBuffer);

            byte[] dataForCrcBytes = new byte[dataLength];
            forCrc.getBytes(0, dataForCrcBytes);
            int crc = CrcUtil.calculate(dataForCrcBytes);
            msg.setCrc((short) crc);

            out.writeByte(msg.getStartFlag());
            out.writeByte(msg.getDataLength());
            out.writeBytes(forCrc);
            out.writeShortLE(msg.getCrc()); // 使用小端序写入CRC
        } finally {
            forCrc.release();
            bodyBuffer.release();
        }
    }

    @Override
    protected void decode(ChannelHandlerContext ctx, ByteBuf in, List<Object> out) throws Exception {
        // 协议最小长度：起始标志(1) + 数据长度(1) + 序列号(2) + 加密标志(1) + 帧类型(1) + CRC(2) = 8
        if (in.readableBytes() < 8) {
            return;
        }

        // ================== 前置快速失败检查 ==================
        in.markReaderIndex();
        byte startFlag = in.getByte(in.readerIndex());
        if (startFlag != Constants.Protocol.START_FLAG) {
            log.error("Invalid start flag: 0x{}, expected: 0x{}",
                    Integer.toHexString(startFlag & 0xFF), Integer.toHexString(Constants.Protocol.START_FLAG & 0xFF));
            in.skipBytes(1); // 跳过一个字节，继续尝试解析
            return;
        }

        // ================== 协议头解析 ==================
        byte dataLength = in.getByte(in.readerIndex() + 1);
        if (dataLength < 4) { // 数据长度必须至少包含序列号(2)+加密标志(1)+帧类型(1)
            log.error("Invalid data length: {}, must be at least 4", dataLength);
            in.skipBytes(1);
            return;
        }

        // 计算消息体长度和帧总长度
        int bodyLength = dataLength - 4;
        int frameLength = 1 + 1 + dataLength + 2; // 起始标志(1) + 数据长度(1) + 数据内容(dataLength) + CRC(2)

        // 检查是否有足够的字节可读
        if (in.readableBytes() < frameLength) {
            in.resetReaderIndex();
            return;
        }

        // ================== CRC校验 ==================
        // 提取用于CRC校验的数据（序列号+加密标志+帧类型+消息体）
        byte[] dataForCrc = new byte[dataLength];
        in.getBytes(in.readerIndex() + 2, dataForCrc);

        // 获取报文中的CRC值（仅小端）
        int crcPos = in.readerIndex() + 2 + dataLength;
        int actualCrc = in.getUnsignedShortLE(crcPos);

        // 计算期望的CRC值
        int expectedCrc = CrcUtil.calculate(dataForCrc);

        // 校验CRC（仅小端）
        if (expectedCrc != actualCrc) {
            log.error("CRC check failed. Expected: 0x{}, Actual: 0x{}. Discarding message.",
                    Integer.toHexString(expectedCrc),
                    Integer.toHexString(actualCrc));
            in.skipBytes(frameLength); // 丢弃无效消息
            return;
        }

        log.info("CRC check successful. CRC: 0x{}", Integer.toHexString(expectedCrc));

        // ================== 解析消息字段 ==================
        startFlag = in.readByte();
        dataLength = in.readByte();
        short sequenceNumber = in.readShortLE(); // 使用小端序读取序列号
        byte encryptFlag = in.readByte();
        byte frameType = in.readByte();

        // 读取消息体
        ByteBuf bodyBuffer = in.readSlice(bodyLength); // 使用slice而不是readBytes避免复制
        ByteBuf bodyCopy = bodyBuffer.copy(); // 创建副本用于解码
        in.skipBytes(2); // 跳过CRC

        // ================== 解码消息体 ==================
        IMessageDecoder<?> codec = codecFactory.getDecoder(frameType);
        if (codec == null) {
            log.error("Unknown frameType for decoding: {}", frameType);
            return;
        }

        try {
            Object body = codec.decode(bodyCopy);

            // 构建完整消息
            YunChargeMessage<?> message = new YunChargeMessage<>(sequenceNumber, frameType, body);
            message.setStartFlag(startFlag);
            message.setDataLength(dataLength);
            message.setEncryptFlag(encryptFlag);
            message.setCrc((short) actualCrc);

            out.add(message);
        } finally {
            bodyCopy.release();
        }
    }
}
