package com.sailfish.gateway.adapter.in.kafka.mapper;

import com.sailfish.gateway.adapter.mapper.TimestampMapper;
import com.sailfish.gateway.kafka.message.downstream.Downstream;
import com.sailfish.gateway.protocol.dto.downstream.RemoteStartCommand;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RemoteStartCommandMapper {
    RemoteStartCommandMapper INSTANCE = Mappers.getMapper(RemoteStartCommandMapper.class);

    RemoteStartCommand toDto(Downstream.RemoteStartCommand proto);
}
