package com.sailfish.gateway.adapter.out.kafka.mapper;

import com.sailfish.gateway.adapter.mapper.TimestampMapper;
import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.TimeSettingReply;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring", uses = TimestampMapper.class)
public interface TimeSettingReplyMapper {
    TimeSettingReplyMapper INSTANCE = Mappers.getMapper(TimeSettingReplyMapper.class);

    @Mapping(target = "currentTime", qualifiedByName = "localDateTimeToTimestamp")
    Upstream.TimeSettingReply toProto(TimeSettingReply dto);
}
