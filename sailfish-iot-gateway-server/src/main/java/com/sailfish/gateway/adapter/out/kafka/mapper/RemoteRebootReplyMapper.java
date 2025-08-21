package com.sailfish.gateway.adapter.out.kafka.mapper;

import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.RemoteRebootReply;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RemoteRebootReplyMapper {
    RemoteRebootReplyMapper INSTANCE = Mappers.getMapper(RemoteRebootReplyMapper.class);

    Upstream.RemoteRebootReply toProto(RemoteRebootReply dto);
}
