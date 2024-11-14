package com.challenge.core.mapper;

import com.challenge.core.controller.dto.CarDTO;
import com.challenge.core.controller.dto.CreateCarDTO;
import com.challenge.core.controller.dto.UpdateCarDTO;
import com.challenge.core.domain.Car;
import org.mapstruct.*;

import java.util.List;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE
)
public interface CarMapper {

    Car toEntity(CreateCarDTO dto);

    @Mapping(target = "user.id", source = "userId")
    Car toEntity(CreateCarDTO dto, Long userId);

    CarDTO toDTO(Car entity);

    List<CarDTO> toDTOs(List<Car> entities);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    Car partialUpdate(UpdateCarDTO dto, @MappingTarget Car entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "user", ignore = true)
    Car fullUpdate(UpdateCarDTO dto, @MappingTarget Car entity);
}
