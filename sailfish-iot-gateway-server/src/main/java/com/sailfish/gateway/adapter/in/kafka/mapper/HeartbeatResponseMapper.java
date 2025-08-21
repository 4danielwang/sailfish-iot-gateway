package com.sailfish.gateway.adapter.in.kafka.mapper;

import com.sailfish.gateway.adapter.mapper.TimestampMapper;
import com.sailfish.gateway.kafka.message.downstream.Downstream;
import com.sailfish.gateway.protocol.dto.downstream.HeartbeatResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface HeartbeatResponseMapper {
    HeartbeatResponseMapper INSTANCE = Mappers.getMapper(HeartbeatResponseMapper.class);

    HeartbeatResponse toDto(Downstream.HeartbeatResponse proto);
}
