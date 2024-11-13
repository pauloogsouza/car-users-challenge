package com.challenge.core.repository;

import com.challenge.core.domain.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    boolean existsByLicensePlateIn(List<String> plates);
}
