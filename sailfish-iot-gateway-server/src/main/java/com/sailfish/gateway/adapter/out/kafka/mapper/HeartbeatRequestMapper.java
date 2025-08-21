package com.sailfish.gateway.adapter.out.kafka.mapper;


import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.HeartbeatRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface HeartbeatRequestMapper {
    HeartbeatRequestMapper INSTANCE = Mappers.getMapper(HeartbeatRequestMapper.class);

    Upstream.HeartbeatRequest toProto(HeartbeatRequest dto);
}
