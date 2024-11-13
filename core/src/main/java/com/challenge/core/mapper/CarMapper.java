package com.challenge.core.mapper;

import com.challenge.core.controller.dto.CarDTO;
import com.challenge.core.controller.dto.CreateCarDTO;
import com.challenge.core.domain.Car;
import org.mapstruct.*;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface CarMapper {

    Car toEntity(CreateCarDTO dto);

    CarDTO toDTO(Car entity);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Car partialUpdate(CarDTO dto, @MappingTarget Car entity);
}
