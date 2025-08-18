package com.sailfish.gateway.adapter.in.dubbo;

import org.apache.dubbo.config.annotation.DubboService;

/**
 * @author wangpeixin
 * @since 2025/8/16 15:07
 */
@DubboService
public class DemoService implements IDemoSerivce{

    @Override
    public String sayHello(String name) {
        return "Hello, " + name + "!";
    }
}


