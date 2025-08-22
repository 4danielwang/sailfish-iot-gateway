
package com.sailfish.admin.controller;

import com.sailfish.admin.service.GatewayInstanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.annotation.Resource;
import java.util.List;

/**
 * 网关实例管理API
 * <p>
 * 提供查询和管理网关服务实例相关信息的RESTful接口。
 *
 * @author sailfish
 */
@RestController
@RequestMapping("/")
public class GatewayInstanceController {

    @Autowired
    private GatewayInstanceService gatewayInstanceService;

    /**
     * 获取所有在线的 sailfish-iot-gateway-server 服务实例的唯一ID列表。
     *
     * @return 返回一个包含所有实例UUID的字符串列表。
     */
    @GetMapping("/list")
    public List<String> getGatewayInstanceIds() {
        return gatewayInstanceService.getGatewayInstanceIds();
    }
}
