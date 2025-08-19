package com.sailfish.gateway.common;

/**
 * 系统常量定义
 *
 * @author sailfish
 */
public final class Constants {

    private Constants() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * 云快充1.5协议相关常量
     */
    public static final class Protocol {
        /** 协议起始标志 */
        public static final byte START_FLAG = (byte) 0x68;

        /** 协议头长度：起始标志(1) + 数据长度(1) + 序列号(2) + 加密标志(1) + 帧类型(1) = 6字节 */
        public static final int HEADER_LENGTH = 6;

        /** 最小帧长度：头部 + 校验码(2) = 8字节 */
        public static final int MIN_FRAME_LENGTH = HEADER_LENGTH + 2;

        /** 最大数据长度 */
        public static final int MAX_DATA_LENGTH = 200;

        /** 最大帧长度：头部 + 最大数据长度 + 校验码 */
        public static final int MAX_FRAME_LENGTH = 256;

        /** 数据长度字段偏移（第2个字节） */
        public static final int LENGTH_FIELD_OFFSET = 1;

        /** 数据长度字段长度 */
        public static final int LENGTH_FIELD_LENGTH = 1;

        /** 长度调整值 */
        public static final int LENGTH_ADJUSTMENT = 2;

        /** 需要跳过的初始字节数 */
        public static final int INITIAL_BYTES_TO_STRIP = 0;

        /** 序列号字段偏移（第3-4个字节） */
        public static final int SEQUENCE_FIELD_OFFSET = 2;

        /** 加密标志（固定值） */
        public static final byte ENCRYPT_FLAG = (byte) 0x00;

        /** 帧类型字段偏移（第6个字节） */
        public static final int FRAME_TYPE_OFFSET = 5;
    }

    /**
     * 云快充1.5协议帧类型常量
     */
    public static final class FrameType {
        /** 登录认证 */
        public static final byte LOGIN_AUTH = 0x01;
        /** 登录认证应答 */
        public static final byte LOGIN_AUTH_RESP = 0x02;
        /** 心跳包 */
        public static final byte HEARTBEAT = 0x03;
        /** 心跳应答 */
        public static final byte HEARTBEAT_RESP = 0x04;
        /** 计费模型验证请求 */
        public static final byte BILLING_MODEL_VERIFY_REQ = 0x05;
        /** 计费模型验证请求应答 */
        public static final byte BILLING_MODEL_VERIFY_RESP = 0x06;
        /** 计费模型请求 */
        public static final byte BILLING_MODEL_REQ = 0x09;
        /** 计费模型请求应答 */
        public static final byte BILLING_MODEL_RESP = 0x0A;
        /** 离线监测数据上报 */
        public static final byte OFFLINE_MONITOR_DATA = 0x13;
        /** 远程开机命令回复 */
        public static final byte REMOTE_START_REPLY = 0x33;
        /** 远程开机命令 */
        public static final byte REMOTE_START_CMD = 0x34;
        /** 远程停机命令回复 */
        public static final byte REMOTE_STOP_REPLY = 0x35;
        /** 远程停机命令 */
        public static final byte REMOTE_STOP_CMD = 0x36;
        /** 交易记录 */
        public static final byte TRANSACTION_RECORD = 0x3B;
        /** 交易记录确认 */
        public static final byte TRANSACTION_RECORD_ACK = 0x40;
        /** 对时设置应答 */
        public static final byte TIME_SYNC_RESP = 0x55;
        /** 对时设置 */
        public static final byte TIME_SYNC_CMD = 0x56;
        /** 计费模型设置应答 */
        public static final byte BILLING_MODEL_SET_RESP = 0x57;
        /** 计费模型设置 */
        public static final byte BILLING_MODEL_SET_CMD = 0x58;
        /** 远程重启应答 */
        public static final byte REMOTE_RESTART_RESP = (byte) 0x91;
        /** 远程重启 */
        public static final byte REMOTE_RESTART_CMD = (byte) 0x92;
        /** 远程更新应答 */
        public static final byte REMOTE_UPDATE_RESP = (byte) 0x93;
        /** 远程更新 */
        public static final byte REMOTE_UPDATE_CMD = (byte) 0x94;
    }

    /**
     * 会话相关常量
     */
    public static final class Session {
        /** 设备ID最大长度 */
        public static final int MAX_DEVICE_ID_LENGTH = 32;

        /** 序列号最大值 */
        public static final int MAX_SEQUENCE_NUMBER = 65535;

        /** 心跳超时默认时间（秒） */
        public static final int DEFAULT_HEARTBEAT_TIMEOUT = 300;
    }

    /**
     * Kafka相关常量
     */
    public static final class Kafka {
        /** 上行业务数据Topic */
        public static final String UPSTREAM_DATA_TOPIC = "sailfish-iot-upstream-data";

        /** 下行响应Topic前缀 */
        public static final String DOWNSTREAM_REPLY_TOPIC_PREFIX = "sailfish-iot-downstream-reply-";

        /** reply_to字段名 */
        public static final String REPLY_TO_HEADER = "reply_to";

        /** 设备ID字段名 */
        public static final String DEVICE_ID_HEADER = "device_id";

        /** 消息类型字段名 */
        public static final String MESSAGE_TYPE_HEADER = "message_type";

        /** 序列号字段名 */
        public static final String SEQUENCE_HEADER = "sequence";
    }

    /**
     * 线程池相关常量
     */
    public static final class ThreadPool {
        /** 业务处理线程池名称 */
        public static final String BUSINESS_EXECUTOR = "businessExecutor";

        /** Netty Boss线程组名称 */
        public static final String BOSS_GROUP = "bossGroup";

        /** Netty Worker线程组名称 */
        public static final String WORKER_GROUP = "workerGroup";
    }
}
