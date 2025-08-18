package com.sailfish.gateway.common.utils;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
import com.sailfish.gateway.common.enums.MessageDirection;

/**
 * 命令注解工具类
 * 用于获取消息类上的@YunChargeCommand注解信息
 *
 * @author sailfish
 */
public final class CommandAnnotationUtil {

    private CommandAnnotationUtil() {
        throw new UnsupportedOperationException("This is a utility class and cannot be instantiated");
    }

    /**
     * 获取帧类型编号
     *
     * @param messageClass 消息类
     * @return 帧类型编号，如果没有注解则返回-1
     */
    public static byte getFrameType(Class<?> messageClass) {
        YunChargeCommand annotation = messageClass.getAnnotation(YunChargeCommand.class);
        return annotation != null ? annotation.frameType() : -1;
    }

    /**
     * 获取消息方向
     *
     * @param messageClass 消息类
     * @return 消息方向，如果没有注解则返回null
     */
    public static MessageDirection getDirection(Class<?> messageClass) {
        YunChargeCommand annotation = messageClass.getAnnotation(YunChargeCommand.class);
        return annotation != null ? annotation.direction() : null;
    }

    /**
     * 获取命令描述
     *
     * @param messageClass 消息类
     * @return 命令描述，如果没有注解则返回空字符串
     */
    public static String getDescription(Class<?> messageClass) {
        YunChargeCommand annotation = messageClass.getAnnotation(YunChargeCommand.class);
        return annotation != null ? annotation.description() : "";
    }

    /**
     * 是否需要回复
     *
     * @param messageClass 消息类
     * @return 是否需要回复，如果没有注解则返回false
     */
    public static boolean needReply(Class<?> messageClass) {
        YunChargeCommand annotation = messageClass.getAnnotation(YunChargeCommand.class);
        return annotation != null && annotation.needReply();
    }

    /**
     * 检查是否有YunChargeCommand注解
     *
     * @param messageClass 消息类
     * @return 是否有注解
     */
    public static boolean hasAnnotation(Class<?> messageClass) {
        return messageClass.isAnnotationPresent(YunChargeCommand.class);
    }

    /**
     * 获取注解信息的字符串表示
     *
     * @param messageClass 消息类
     * @return 注解信息字符串
     */
    public static String getAnnotationInfo(Class<?> messageClass) {
        YunChargeCommand annotation = messageClass.getAnnotation(YunChargeCommand.class);
        if (annotation == null) {
            return "No @YunChargeCommand annotation";
        }

        return String.format("@YunChargeCommand(frameType=0x%02X, direction=%s, description=\"%s\", needReply=%s)",
                annotation.frameType(),
                annotation.direction(),
                annotation.description(),
                annotation.needReply());
    }
}
