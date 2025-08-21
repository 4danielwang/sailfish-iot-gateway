package com.sailfish.gateway.adapter.out.kafka.mapper;

import com.sailfish.gateway.adapter.mapper.TimestampMapper;
import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.TransactionRecord;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring",uses = TimestampMapper.class)
public interface TransactionRecordMapper {

    TransactionRecordMapper INSTANCE = Mappers.getMapper(TransactionRecordMapper.class);

    @Mapping(target = "startTime", qualifiedByName = "localDateTimeToTimestamp")
    @Mapping(target = "endTime", qualifiedByName = "localDateTimeToTimestamp")
    @Mapping(target = "transactionTime", qualifiedByName = "localDateTimeToTimestamp")
    Upstream.TransactionRecord toProto(TransactionRecord dto);
}
