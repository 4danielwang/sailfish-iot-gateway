package com.sailfish.gateway.common.utils;

import io.netty.buffer.ByteBufUtil;

/**
 * BCD编码解码工具
 *
 * @author wangpeixin
 * @since 2025/7/9 10:04
 */
public class BCDUtil {

    private static final String HEX = "0123456789ABCDEF";

    /**
     * 十进制 转 BCD字节数组
     *
     * @param num long （8字节）
     * @return byte[]
     */
    public static byte[] longToBcdBytes(long num) {
        int digits = 0;
        long temp = num;

        // 处理0的特殊情况
        if (temp == 0) {
            digits = 1;
        } else {
            while (temp != 0) {
                digits++;
                temp /= 10;
            }
        }

        int byteLen = digits % 2 == 0 ? digits / 2 : (digits + 1) / 2;
        byte[] bcd = new byte[byteLen];

        for (int i = 0; i < digits; i++) {
            byte tmp = (byte) (num % 10);
            if (i % 2 == 0) {
                bcd[i / 2] = tmp;
            } else {
                bcd[i / 2] |= (byte) (tmp << 4);
            }
            num /= 10;
        }

        // 反转字节数组
        for (int i = 0; i < byteLen / 2; i++) {
            byte tmp = bcd[i];
            bcd[i] = bcd[byteLen - i - 1];
            bcd[byteLen - i - 1] = tmp;
        }

        return bcd;
    }

    /**
     * BCD字节数组 转 十进制
     *
     * @param bcd byte[]
     * @return long
     */
    public static long bcdBytesToLong(byte[] bcd) {
        return Long.parseLong(BCDUtil.toString(bcd));
    }

    /**
     * bcd字节数组 转 数字字符串
     *
     * @param bcd byte[]
     * @return String
     */
    public static String toString(byte[] bcd) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bcd) {
            sb.append(toString(b));
        }
        return sb.toString();
    }

    /**
     * 单个字节BCD 转 数字字符串
     *
     * @param bcd byte
     * @return String
     */
    public static String toString(byte bcd) {
        StringBuilder sb = new StringBuilder();
        byte high = (byte) (bcd & 0xf0);
        high >>>= (byte) 4;
        high = (byte) (high & 0x0f);
        byte low = (byte) (bcd & 0x0f);

        sb.append(high);
        sb.append(low);
        return sb.toString();
    }

    /**
     * 数字字符串 转 BCD字节数组
     *
     * @param str 数字字符串
     * @return BCD字节数组
     */
    public static byte[] numStrToBcdBytes(String str) {
        return stringToBcdBytes(str, str.length() / 2);
    }


    /**
     * ASCII转BCD
     */
    public static byte ascII2Bcd(byte asc) {
        if ((asc >= '0') && (asc <= '9')) {
            return (byte) (asc - '0');
        } else if ((asc >= 'A') && (asc <= 'F')) {
            return (byte) (asc - 'A' + 10);
        } else if ((asc >= 'a') && (asc <= 'f')) {
            return (byte) (asc - 'a' + 10);
        } else {
            return (byte) (asc - 48);
        }
    }

    /**
     * BCD 转 数字
     *
     * @param bcd byte
     * @return int
     */
    public static int bcdByteToInt(byte bcd) {
        return ((bcd & 0xF0) >>> 4) * 10 + (bcd & 0x0F);
    }

    public static byte intToBcdByte(int val) {
        return (byte) (((val / 10) << 4) | (val % 10));
    }


    /**
     * char to byte
     *
     * @param c char
     * @return byte
     */
    private static byte charToByte(char c) {
        return (byte) HEX.indexOf(c);
    }

    /**
     * Hex 转 BCD字节数组
     *
     * @param hex String
     * @return BCD字节数组
     */
    public static byte[] toBytes(String hex) {
        int len = (hex.length() / 2);
        byte[] result = new byte[len];
        char[] cr = hex.toCharArray();

        for (int i = 0; i < len; i++) {
            int pos = i * 2;
            result[i] = (byte) (charToByte(cr[pos]) << 4 | charToByte(cr[pos + 1]));
        }

        return result;
    }

    /**
     * BCD字节数组 转 Hex
     *
     * @param bcd BCD字节数组
     * @return Hex
     */
    public static String bcdBytesToHex(byte[] bcd) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bcd) {
            int highNibble = (b >> 4) & 0x0F;
            int lowNibble = b & 0x0F;
            sb.append(Integer.toHexString(highNibble));
            sb.append(Integer.toHexString(lowNibble));
        }
        return sb.toString().toUpperCase();
    }

    /**
     * 填充BCD字节数组到指定长度（不足补0）
     *
     * @param source 源BCD字节数组
     * @param targetLength 目标长度
     * @return 填充后的字节数组
     */
    public static byte[] padBcdBytes(byte[] source, int targetLength) {
        if (source.length >= targetLength) {
            return source;
        }

        byte[] result = new byte[targetLength];
        System.arraycopy(source, 0, result, 0, source.length);
        return result;
    }

    /**
     * BCD字节数组 转 字符串
     *
     * @param bcd byte[]
     * @return String
     */
    public static String bcdBytesToString(byte[] bcd) {
        StringBuilder sb = new StringBuilder();
        for (byte b : bcd) {
            sb.append(bcdByteToString(b));
        }
        return sb.toString();
    }

    /**
     * 单个字节BCD 转 数字字符串
     */
    public static String bcdByteToString(byte bcd) {
        byte high = (byte) ((bcd & 0xF0) >> 4);
        byte low = (byte) (bcd & 0x0F);
        return "" + high + low;
    }


    /**
     * 字符串 转 BCD字节数组
     *
     * @param str    数字字符串
     * @param length 期望的字节数组长度，不足时在前面补0x00
     * @return BCD字节数组
     */
    public static byte[] stringToBcdBytes(String str, int length) {
        if (str == null) {
            str = "";
        }
        int len = str.length();
        if (len % 2 != 0) {
            str = "0" + str;
            len++;
        }
        if (len / 2 > length) {
            throw new IllegalArgumentException("String length is too long for BCD encoding with specified length");

        }
        byte[] bcd = new byte[length];
        byte[] strBytes = str.getBytes();
        int bcdIndex = length - len / 2;
        for (int i = 0; i < len; i += 2) {
            byte high = (byte) (strBytes[i] - '0');
            byte low = (byte) (strBytes[i + 1] - '0');
            bcd[bcdIndex++] = (byte) ((high << 4) | low);
        }
        return bcd;
    }

    public static void main(String[] args) {
        byte[] bytes = numStrToBcdBytes("32010200000000111511161555350260");
        System.out.println(ByteBufUtil.hexDump(bytes));
    }
}

