package com.sailfish.gateway.adapter.out.kafka.mapper;


import com.sailfish.gateway.kafka.message.upstream.Upstream;
import com.sailfish.gateway.protocol.dto.upstream.LoginAuthRequest;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface LoginAuthRequestMapper {
    LoginAuthRequestMapper INSTANCE = Mappers.getMapper(LoginAuthRequestMapper.class);

    Upstream.LoginAuthRequest toProto(LoginAuthRequest dto);
}
