package com.sailfish.gateway.adapter.out.kafka.mapper;

import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.RemoteStartCommandReply;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RemoteStartCommandReplyMapper {
    RemoteStartCommandReplyMapper INSTANCE = Mappers.getMapper(RemoteStartCommandReplyMapper.class);

    Upstream.RemoteStartCommandReply toProto(RemoteStartCommandReply dto);
}
