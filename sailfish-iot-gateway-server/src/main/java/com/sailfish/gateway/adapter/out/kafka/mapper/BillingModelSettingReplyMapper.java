package com.sailfish.gateway.adapter.out.kafka.mapper;

import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.BillingModelSettingReply;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BillingModelSettingReplyMapper {
    BillingModelSettingReplyMapper INSTANCE = Mappers.getMapper(BillingModelSettingReplyMapper.class);

    Upstream.BillingModelSettingReply toProto(BillingModelSettingReply dto);
}
