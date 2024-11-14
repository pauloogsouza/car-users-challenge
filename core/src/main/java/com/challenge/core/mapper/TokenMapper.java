package com.challenge.core.mapper;

import com.challenge.core.controller.dto.TokenDTO;
import org.mapstruct.Mapper;
import org.mapstruct.MappingConstants;
import org.mapstruct.ReportingPolicy;
import org.springframework.security.oauth2.jwt.Jwt;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface TokenMapper {

    TokenDTO toDTO(Jwt jwt);
}
