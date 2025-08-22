
package com.sailfish.admin.service;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

/**
 * 网关实例服务实现
 *
 * @author sailfish
 */
@Service
public class GatewayInstanceServiceImpl implements GatewayInstanceService {

    private static final String GATEWAY_SERVICE_ID = "sailfish-iot-gateway-server";
    private static final String INSTANCE_ID_METADATA_KEY = "instance-id";

    @Resource
    private DiscoveryClient discoveryClient;

    /**
     * 从服务发现组件（如Nacos）中获取所有网关实例的唯一ID列表。
     *
     * @return 返回包含所有实例UUID的列表。
     */
    @Override
    public List<String> getGatewayInstanceIds() {
        List<ServiceInstance> instances = discoveryClient.getInstances(GATEWAY_SERVICE_ID);
        if (instances == null || instances.isEmpty()) {
            return Collections.emptyList();
        }

        return instances.stream()
                .map(instance -> instance.getMetadata().get(INSTANCE_ID_METADATA_KEY))
                .filter(Objects::nonNull)
                .collect(Collectors.toList());
    }
}
