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
 * @author sailfish
 * @date 2024-07-31
 */
@Slf4j
@Component
public class CommandHandlerFactory {

    @Autowired
    private ApplicationContext applicationContext;

    private final Map<String, ICommandHandler> handlerMap = new HashMap<>();

    @PostConstruct
    public void init() {
        Map<String, Object> beans = applicationContext.getBeansWithAnnotation(CommandHandler.class);
        for (Object bean : beans.values()) {
            if (bean instanceof ICommandHandler) {
                CommandHandler annotation = bean.getClass().getAnnotation(CommandHandler.class);
                byte frameType = annotation.frameType();
                String key = generateKey(frameType);
                if (handlerMap.containsKey(key)) {
                    log.warn("Duplicate handler for frameType: {}", String.format("0x%02X", frameType));
                }
                handlerMap.put(key, (ICommandHandler) bean);
                log.info("Registered handler for frameType: {}, handler: {}", String.format("0x%02X", frameType), bean.getClass().getSimpleName());
            }
        }
    }

    public ICommandHandler getHandler(byte frameType) {
        String key = generateKey(frameType);
        return handlerMap.get(key);
    }

    private String generateKey(byte frameType) {
        return String.format("%d", frameType);
    }
}
