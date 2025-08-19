package com.sailfish.gateway.protocol.codec;

import com.sailfish.gateway.common.annotation.MessageCodec;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;
import java.util.HashMap;
import java.util.Map;

@Component
public class MessageBodyCodecFactory {

    @Autowired
    private ApplicationContext applicationContext;

    private final Map<Byte, IMessageEncoder<?>> encoderMap = new HashMap<>();
    private final Map<Byte, IMessageDecoder<?>> decoderMap = new HashMap<>();

    @PostConstruct
    public void init() {
        Map<String, Object> beans = applicationContext.getBeansWithAnnotation(MessageCodec.class);
        for (Object bean : beans.values()) {
            MessageCodec annotation = bean.getClass().getAnnotation(MessageCodec.class);
            if (annotation != null) {
                if (bean instanceof IMessageEncoder) {
                    encoderMap.put(annotation.frameType(), (IMessageEncoder<?>) bean);
                }
                if (bean instanceof IMessageDecoder) {
                    decoderMap.put(annotation.frameType(), (IMessageDecoder<?>) bean);
                }
            }
        }
    }

    public IMessageEncoder<?> getEncoder(byte frameType) {
        return encoderMap.get(frameType);
    }

    public IMessageDecoder<?> getDecoder(byte frameType) {
        return decoderMap.get(frameType);
    }
}

