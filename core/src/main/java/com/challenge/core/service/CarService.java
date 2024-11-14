package com.challenge.core.service;

import com.challenge.core.controller.dto.CarDTO;
import com.challenge.core.controller.dto.CreateCarDTO;
import com.challenge.core.controller.dto.UpdateCarDTO;
import com.challenge.core.domain.Car;
import com.challenge.core.enums.EApplicationError;
import com.challenge.core.exception.CarUsersException;
import com.challenge.core.mapper.CarMapper;
import com.challenge.core.repository.CarRepository;
import com.challenge.core.util.AuthUtility;
import lombok.RequiredArgsConstructor;
import org.apache.commons.lang3.StringUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository repository;

    private final CarMapper mapper;

    @Transactional(readOnly = true)
    public boolean existsByLicensePlateIn(final List<String> plates) {
        return repository.existsByLicensePlateInIgnoreCase(plates);
    }

    @Transactional(readOnly = true)
    public List<CarDTO> findAllByLoggedUser() {
        var loggedUser = AuthUtility.getLoggedUser();

        var cars = repository.findAllByUserIdOrderByUsesDescModelAsc(loggedUser.getId());

        return mapper.toDTOs(cars);
    }

    @Transactional
    public CarDTO findByIdForLoggedUser(final Long id) {
        var loggedUser = AuthUtility.getLoggedUser();

        var car = repository.findByIdAndUserId(id, loggedUser.getId())
                .orElseThrow(() -> new CarUsersException(EApplicationError.CAR_NOT_FOUND));

        car.setUses(car.getUses() + 1);

        return mapper.toDTO(car);
    }

    @Transactional
    public CarDTO createForLoggedUser(final CreateCarDTO dto) {
        if (repository.existsByLicensePlateIgnoreCase(dto.licensePlate())) {
            throw new CarUsersException(EApplicationError.LICENSE_PLATE_ALREADY_EXISTS);
        }

        var loggedUser = AuthUtility.getLoggedUser();

        var car = mapper.toEntity(dto, loggedUser.getId());

        return mapper.toDTO(repository.save(car));
    }

    @Transactional
    public void deleteForLoggedUser(final Long id) {
        var loggedUser = AuthUtility.getLoggedUser();
        repository.deleteByIdAndUserId(id, loggedUser.getId());
    }

    @Transactional
    public CarDTO updateForLoggedUser(final Long id, final UpdateCarDTO dto) {
        var loggedUser = AuthUtility.getLoggedUser();

        Car current = repository.findByIdAndUserId(id, loggedUser.getId())
                .orElseThrow(() -> new CarUsersException(EApplicationError.CAR_NOT_FOUND));

        if (!StringUtils.equalsIgnoreCase(current.getLicensePlate(), dto.licensePlate()) &&
            repository.existsByLicensePlateIgnoreCase(dto.licensePlate())) {
            throw new CarUsersException(EApplicationError.LICENSE_PLATE_ALREADY_EXISTS);
        }

        Car toUpdate = mapper.fullUpdate(dto, current);

        return mapper.toDTO(repository.save(toUpdate));
    }
}
