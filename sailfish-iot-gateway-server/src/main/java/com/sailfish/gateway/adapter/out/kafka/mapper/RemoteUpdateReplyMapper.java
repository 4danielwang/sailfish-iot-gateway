package com.sailfish.gateway.adapter.out.kafka.mapper;

import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.RemoteUpdateReply;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface RemoteUpdateReplyMapper {
    RemoteUpdateReplyMapper INSTANCE = Mappers.getMapper(RemoteUpdateReplyMapper.class);

    Upstream.RemoteUpdateReply toProto(RemoteUpdateReply dto);
}
