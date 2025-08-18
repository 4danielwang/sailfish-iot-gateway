package com.sailfish.gateway.common.enums;

/**
 * 消息方向枚举
 * 
 * @author sailfish
 */
public enum MessageDirection {
    
    /** 上行消息（从设备到平台） */
    UPSTREAM("UPSTREAM", "上行消息"),
    
    /** 上行回复消息（设备对下行消息的回复） */
    UPSTREAM_REPLY("UPSTREAM_REPLY", "上行回复消息"),
    
    /** 下行消息（从平台到设备） */
    DOWNSTREAM("DOWNSTREAM", "下行消息"),
    
    /** 下行回复消息（平台对上行消息的回复） */
    DOWNSTREAM_REPLY("DOWNSTREAM_REPLY", "下行回复消息");

    private final String code;
    private final String description;

    MessageDirection(String code, String description) {
        this.code = code;
        this.description = description;
    }

    public String getCode() {
        return code;
    }

    public String getDescription() {
        return description;
    }

    /**
     * 根据code获取枚举
     */
    public static MessageDirection fromCode(String code) {
        for (MessageDirection direction : values()) {
            if (direction.code.equals(code)) {
                return direction;
            }
        }
        throw new IllegalArgumentException("未知的消息方向: " + code);
    }
}
