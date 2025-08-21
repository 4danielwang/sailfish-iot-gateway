package com.sailfish.gateway.adapter.out.kafka.mapper;


import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.BillingModelValidationRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BillingModelValidationRequestMapper {
    BillingModelValidationRequestMapper INSTANCE = Mappers.getMapper(BillingModelValidationRequestMapper.class);

    Upstream.BillingModelValidationRequest toProto(BillingModelValidationRequest dto);
}
