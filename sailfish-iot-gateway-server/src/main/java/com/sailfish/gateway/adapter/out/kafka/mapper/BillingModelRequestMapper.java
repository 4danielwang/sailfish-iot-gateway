package com.sailfish.gateway.adapter.out.kafka.mapper;


import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.BillingModelRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BillingModelRequestMapper {
    BillingModelRequestMapper INSTANCE = Mappers.getMapper(BillingModelRequestMapper.class);

    Upstream.BillingModelRequest toProto(BillingModelRequest dto);
}
