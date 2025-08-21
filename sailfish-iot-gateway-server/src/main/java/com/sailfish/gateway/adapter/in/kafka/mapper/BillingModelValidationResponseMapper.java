package com.sailfish.gateway.adapter.in.kafka.mapper;

import com.sailfish.gateway.adapter.mapper.TimestampMapper;
import com.sailfish.gateway.kafka.message.downstream.Downstream;
import com.sailfish.gateway.protocol.dto.downstream.BillingModelValidationResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BillingModelValidationResponseMapper {
    BillingModelValidationResponseMapper INSTANCE = Mappers.getMapper(BillingModelValidationResponseMapper.class);

    BillingModelValidationResponse toDto(Downstream.BillingModelValidationResponse proto);
}
