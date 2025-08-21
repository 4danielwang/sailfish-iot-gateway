package com.sailfish.gateway.adapter.in.kafka.mapper;

import com.sailfish.gateway.adapter.mapper.TimestampMapper;
import com.sailfish.gateway.kafka.message.downstream.Downstream;
import com.sailfish.gateway.protocol.dto.downstream.RemoteUpdate;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RemoteUpdateMapper {
    RemoteUpdateMapper INSTANCE = Mappers.getMapper(RemoteUpdateMapper.class);

    RemoteUpdate toDto(Downstream.RemoteUpdate proto);
}
