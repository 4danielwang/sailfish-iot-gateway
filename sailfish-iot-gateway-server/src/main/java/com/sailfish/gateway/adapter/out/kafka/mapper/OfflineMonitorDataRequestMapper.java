package com.sailfish.gateway.adapter.out.kafka.mapper;


import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.OfflineMonitorDataRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface OfflineMonitorDataRequestMapper {
    OfflineMonitorDataRequestMapper INSTANCE = Mappers.getMapper(OfflineMonitorDataRequestMapper.class);

    Upstream.OfflineMonitorDataRequest toProto(OfflineMonitorDataRequest dto);
}
