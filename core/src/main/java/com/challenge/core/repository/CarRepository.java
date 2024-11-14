package com.challenge.core.repository;

import com.challenge.core.domain.Car;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    boolean existsByLicensePlateInIgnoreCase(List<String> plates);

    boolean existsByLicensePlateIgnoreCase(String plate);

    List<Car> findAllByUserIdOrderByUsesDescModelAsc(Long userId);

    void deleteByIdAndUserId(Long id, Long userId);

    Optional<Car> findByIdAndUserId(Long id, Long userId);
}
