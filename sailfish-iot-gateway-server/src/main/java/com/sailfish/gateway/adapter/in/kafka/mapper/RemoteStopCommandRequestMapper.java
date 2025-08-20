package com.sailfish.gateway.adapter.in.kafka.mapper;

import com.sailfish.gateway.kafka.message.downstream.Downstream;
import com.sailfish.gateway.protocol.dto.downstream.RemoteStopCommandRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RemoteStopCommandRequestMapper {
    RemoteStopCommandRequestMapper INSTANCE = Mappers.getMapper(RemoteStopCommandRequestMapper.class);

    RemoteStopCommandRequest toDto(Downstream.RemoteStopCommandRequest proto);
}
