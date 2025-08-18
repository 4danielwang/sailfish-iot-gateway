package com.sailfish.gateway.protocol.codec;

import com.sailfish.gateway.common.annotation.YunChargeCommand;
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
    private List<IMessageBodyCodec> codecs;

    private final Map<Byte, IMessageBodyCodec<?>> codecMap = new HashMap<>();

    @PostConstruct
    public void init() {
        for (IMessageBodyCodec codec : codecs) {
            YunChargeCommand annotation = codec.getClass().getAnnotation(YunChargeCommand.class);
            if (annotation != null) {
                codecMap.put(annotation.frameType(), codec);
            }
        }
    }

    public IMessageBodyCodec<?> getCodec(byte frameType) {
        return codecMap.get(frameType);
    }
}
