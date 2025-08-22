
package com.sailfish.admin.service;

import java.util.List;

/**
 * 网关实例服务接口
 * <p>
 * 提供查询和管理网关服务实例相关信息的功能。
 *
 * @author sailfish
 */
public interface GatewayInstanceService {

    /**
     * 获取所有 sailfish-iot-gateway-server 服务实例的唯一ID列表。
     *
     * @return 返回一个包含所有实例UUID的字符串列表。如果没有任何实例，则返回空列表。
     */
    List<String> getGatewayInstanceIds();
}
