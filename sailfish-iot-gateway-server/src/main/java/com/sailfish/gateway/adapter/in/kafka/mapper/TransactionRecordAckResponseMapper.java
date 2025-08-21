package com.sailfish.gateway.adapter.in.kafka.mapper;

import com.sailfish.gateway.kafka.message.downstream.Downstream;
import com.sailfish.gateway.protocol.dto.downstream.TransactionRecordAckResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface TransactionRecordAckResponseMapper {
    TransactionRecordAckResponseMapper INSTANCE = Mappers.getMapper(TransactionRecordAckResponseMapper.class);

    TransactionRecordAckResponse toDto(Downstream.TransactionRecordAckResponse proto);
}
