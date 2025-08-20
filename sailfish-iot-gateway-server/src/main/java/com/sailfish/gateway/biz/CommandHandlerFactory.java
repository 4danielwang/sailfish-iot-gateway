package com.sailfish.gateway.biz;

import com.sailfish.gateway.common.annotation.CommandHandler;
import com.sailfish.gateway.common.enums.MessageDirection;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

/**
 * 统一指令处理器工厂
 *
 * @author sailfish
 * @date 2024-07-31
 */
@Slf4j
@Component
public class CommandHandlerFactory {

    @Autowired
    private ApplicationContext applicationContext;

    private final Map<Integer, IUpstreamCommandHandler> upstreamHandlerMap = new HashMap<>();
    private final Map<Integer, IDownstreamCommandHandler<?>> downstreamHandlerMap = new HashMap<>();


    @PostConstruct
    public void init() {
        Map<String, Object> beans = applicationContext.getBeansWithAnnotation(CommandHandler.class);
        for (Object bean : beans.values()) {
            CommandHandler annotation = bean.getClass().getAnnotation(CommandHandler.class);
            int frameType = annotation.frameType();
            MessageDirection direction = annotation.direction();

            switch (direction) {
                case UPSTREAM:
                    if (bean instanceof IUpstreamCommandHandler) {
                        if (upstreamHandlerMap.containsKey(frameType)) {
                            log.warn("Duplicate UPSTREAM handler for frameType: {}", String.format("0x%02X", frameType));
                        }
                        upstreamHandlerMap.put(frameType, (IUpstreamCommandHandler) bean);
                        log.info("Registered UPSTREAM handler for frameType: {}, handler: {}", String.format("0x%02X", frameType), bean.getClass().getSimpleName());
                    }
                    break;
                case DOWNSTREAM:
                    if (bean instanceof IDownstreamCommandHandler) {
                        if (downstreamHandlerMap.containsKey(frameType)) {
                            log.warn("Duplicate DOWNSTREAM handler for frameType: {}", String.format("0x%02X", frameType));
                        }
                        downstreamHandlerMap.put(frameType, (IDownstreamCommandHandler<?>) bean);
                        log.info("Registered DOWNSTREAM handler for frameType: {}, handler: {}", String.format("0x%02X", frameType), bean.getClass().getSimpleName());
                    }
                    break;
                default:
                    log.warn("Unsupported direction '{}' for handler {}", direction, bean.getClass().getSimpleName());
                    break;
            }
        }
    }

    public IUpstreamCommandHandler getUpstreamHandler(int frameType) {
        return upstreamHandlerMap.get(frameType);
    }

    public IDownstreamCommandHandler getDownstreamHandler(int frameType) {
        return downstreamHandlerMap.get(frameType);
    }
}
