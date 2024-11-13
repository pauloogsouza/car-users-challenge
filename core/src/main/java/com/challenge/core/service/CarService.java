package com.challenge.core.service;

import com.challenge.core.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {

    private final CarRepository repository;

    @Transactional(readOnly = true)
    public boolean existsByLicensePlateIn(final List<String> plates) {
        return repository.existsByLicensePlateIn(plates);
    }
}
