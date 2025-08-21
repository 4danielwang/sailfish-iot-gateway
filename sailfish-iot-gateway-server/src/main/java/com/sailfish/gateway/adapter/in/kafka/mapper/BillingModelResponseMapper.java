package com.sailfish.gateway.adapter.in.kafka.mapper;

import com.sailfish.gateway.adapter.mapper.TimestampMapper;
import com.sailfish.gateway.kafka.message.downstream.Downstream;
import com.sailfish.gateway.protocol.dto.downstream.BillingModelResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface BillingModelResponseMapper {
    BillingModelResponseMapper INSTANCE = Mappers.getMapper(BillingModelResponseMapper.class);

    BillingModelResponse toDto(Downstream.BillingModelResponse proto);
}
