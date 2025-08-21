package com.sailfish.gateway.adapter.in.kafka.mapper;

import com.sailfish.gateway.adapter.mapper.TimestampMapper;
import com.sailfish.gateway.kafka.message.downstream.Downstream;
import com.sailfish.gateway.protocol.dto.downstream.TimeSetting;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = TimestampMapper.class)
public interface TimeSettingMapper {
    TimeSettingMapper INSTANCE = Mappers.getMapper(TimeSettingMapper.class);

    @Mapping(target = "currentTime", qualifiedByName = "timestampToLocalDateTime")
    TimeSetting toDto(Downstream.TimeSetting proto);
}
