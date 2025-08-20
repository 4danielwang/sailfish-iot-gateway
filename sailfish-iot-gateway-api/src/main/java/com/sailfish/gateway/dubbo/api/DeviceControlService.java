package com.sailfish.gateway.dubbo.api;

import com.sailfish.gateway.dubbo.dto.CommandResponse;
import com.sailfish.gateway.dubbo.dto.DownstreamMessage;

/**
 * 设备控制服务接口
 * 用于向设备发送下行命令
 */
interface DeviceControlService {

    /**
     * 发送下行命令到设备
     *
     * @param request 下行消息请求，包含设备ID、命令类型和命令内容
     * @return 命令响应结果
     */
    CommandResponse sendDownstreamCommand(DownstreamMessage request);

}
