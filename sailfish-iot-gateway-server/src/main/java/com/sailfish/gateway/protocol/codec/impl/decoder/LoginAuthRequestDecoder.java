package com.sailfish.gateway.protocol.codec.impl.decoder;

import com.sailfish.gateway.common.annotation.MessageCodec;
import com.sailfish.gateway.common.utils.BCDUtil;
import com.sailfish.gateway.protocol.codec.IMessageDecoder;
import com.sailfish.gateway.protocol.dto.upstream.LoginAuthRequest;
import io.netty.buffer.ByteBuf;
import org.springframework.stereotype.Component;

import java.nio.charset.StandardCharsets;

/**
 * 登录认证请求解码器
 * 用于解析设备发送的登录认证请求消息
 * 
 * @author wangpeixin
 */
@Component
@MessageCodec(frameType = 0x01)
public class LoginAuthRequestDecoder implements IMessageDecoder<LoginAuthRequest> {
    @Override
    public LoginAuthRequest decode(ByteBuf bodyBuffer) {
        // 第一步：从ByteBuf中读取所有原始数据
        
        // 读取桩编码（BCD码，7字节）
        byte[] pileCodeBytes = new byte[7];
        bodyBuffer.readBytes(pileCodeBytes);
        
        // 读取桩类型（1字节）- 0表示直流桩，1表示交流桩
        int pileType = bodyBuffer.readUnsignedByte();
        
        // 读取充电枪数量（1字节）
        int gunNumber = bodyBuffer.readUnsignedByte();
        
        // 读取通信协议版本（1字节）- 版本号乘10，v1.0表示0x0A
        int protocolVersion = bodyBuffer.readUnsignedByte();
        
        // 读取程序版本（ASCII码，8字节）
        byte[] programVersionBytes = new byte[8];
        bodyBuffer.readBytes(programVersionBytes);
        
        // 读取网络链接类型（1字节）
        // 0x00-SIM卡 0x01-LAN 0x02-WAN 0x03-其他
        int networkLinkType = bodyBuffer.readUnsignedByte();
        
        // 读取SIM卡号（BCD码，10字节）
        byte[] simCardNumberBytes = new byte[10];
        bodyBuffer.readBytes(simCardNumberBytes);
        
        // 读取运营商类型（1字节）
        // 0x00-移动 0x02-电信 0x03-联通 0x04-其他
        int operatorType = bodyBuffer.readUnsignedByte();
        
        // 第二步：创建对象并设置属性（数据格式转换）
        LoginAuthRequest request = new LoginAuthRequest();
        
        // BCD码转为字符串
        request.setPileCode(BCDUtil.bcdBytesToString(pileCodeBytes));
        
        // 无符号整数转换
        request.setPileType(pileType);
        request.setGunNumber(gunNumber);
        request.setProtocolVersion(protocolVersion);
        
        // ASCII码转为字符串并去除空格
        request.setProgramVersion(new String(programVersionBytes, StandardCharsets.US_ASCII).trim());
        
        request.setNetworkLinkType(networkLinkType);
        
        // BCD码转为字符串
        request.setSimCardNumber(BCDUtil.bcdBytesToString(simCardNumberBytes));
        
        request.setOperatorType(operatorType);
        
        return request;
    }
}
