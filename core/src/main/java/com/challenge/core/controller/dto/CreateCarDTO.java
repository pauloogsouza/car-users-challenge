package com.challenge.core.controller.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record CreateCarDTO(@NotNull Integer year, @NotBlank String licensePlate, @NotBlank String model,
                           @NotBlank String color) {

}
