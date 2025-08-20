package com.sailfish.gateway.adapter.in.kafka.mapper;

import com.sailfish.gateway.kafka.message.downstream.Downstream;
import com.sailfish.gateway.protocol.dto.downstream.RemoteReboot;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper
public interface RemoteRebootMapper {
    RemoteRebootMapper INSTANCE = Mappers.getMapper(RemoteRebootMapper.class);

    RemoteReboot toDto(Downstream.RemoteReboot proto);
}
