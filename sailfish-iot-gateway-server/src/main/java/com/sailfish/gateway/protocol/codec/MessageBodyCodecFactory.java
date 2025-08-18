package com.sailfish.gateway.protocol.codec;

import com.sailfish.gateway.common.annotation.MessageCodec;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class MessageBodyCodecFactory {

    @Autowired
    private ApplicationContext applicationContext;

    private final Map<Byte, IMessageBodyCodec<?>> codecMap = new HashMap<>();

    @PostConstruct
    public void init() {
        Map<String, Object> beans = applicationContext.getBeansWithAnnotation(MessageCodec.class);
        for (Object bean : beans.values()) {
            if (bean instanceof IMessageBodyCodec) {
                IMessageBodyCodec codec = (IMessageBodyCodec) bean;
                MessageCodec annotation = bean.getClass().getAnnotation(MessageCodec.class);
                if (annotation != null) {
                    codecMap.put(annotation.frameType(), codec);
                }
            }
        }
    }

    public IMessageBodyCodec<?> getCodec(byte frameType) {
        return codecMap.get(frameType);
    }
}
