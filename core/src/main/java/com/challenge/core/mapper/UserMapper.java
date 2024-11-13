package com.challenge.core.mapper;

import com.challenge.core.controller.dto.CreateUserDTO;
import com.challenge.core.controller.dto.UpdateUserDTO;
import com.challenge.core.controller.dto.UserDTO;
import com.challenge.core.domain.User;
import org.apache.commons.lang3.StringUtils;
import org.mapstruct.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.List;

@Mapper(
        componentModel = MappingConstants.ComponentModel.SPRING,
        unmappedTargetPolicy = ReportingPolicy.IGNORE,
        uses = CarMapper.class
)
public interface UserMapper {

    @Mapping(target = "password", qualifiedByName = "passwordEncoder")
    User toEntity(CreateUserDTO dto);

    UserDTO toDTO(User entity);

    List<UserDTO> toDTOs(List<User> entities);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    User partialUpdate(UpdateUserDTO dto, @MappingTarget User entity);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "cars", ignore = true)
    @Mapping(target = "password", qualifiedByName = "passwordEncoder")
    User fullUpdate(UpdateUserDTO dto, @MappingTarget User entity);

    @AfterMapping
    default void linkCars(@MappingTarget User user) {
        user.getCars().forEach(car -> car.setUser(user));
    }

    @Named("passwordEncoder")
    default String encode(String password) {
        if (StringUtils.isBlank(password)) {
            return null;
        }
        return new BCryptPasswordEncoder().encode(password);
    }
}
