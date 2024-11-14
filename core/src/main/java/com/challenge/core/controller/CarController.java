package com.challenge.core.controller;

import com.challenge.core.controller.dto.CarDTO;
import com.challenge.core.controller.dto.CreateCarDTO;
import com.challenge.core.controller.dto.UpdateCarDTO;
import com.challenge.core.service.CarService;
import com.challenge.core.util.WebUtility;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
@Tag(name = "Cars")
public class CarController {

    private final CarService service;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            tags = "Cars",
            summary = "API to find cars that belong to the logged user.",
            operationId = "find-all"
    )
    public ResponseEntity<List<CarDTO>> findAllByLoggedUser() {
        return ResponseEntity.ok(service.findAllByLoggedUser());
    }

    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            tags = "Cars",
            summary = "API to find a logged user car by it's id.",
            description = "Cars that don't belong to the logged user will not be returned.",
            operationId = "find-by-id"
    )
    @Parameter(
            name = "id",
            description = "The car id belonging to the logged user to be searched.",
            required = true,
            content = @Content(schema = @Schema(implementation = Long.class))
    )
    public ResponseEntity<CarDTO> findByIdForLoggedUser(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(service.findByIdForLoggedUser(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            tags = "Cars",
            summary = "API to create a car for the logged user.",
            description = "Cars must have a unique plate.",
            operationId = "create-car"
    )
    public ResponseEntity<CarDTO> createForLoggedUser(@RequestBody @Valid CreateCarDTO dto) {
        final var created = service.createForLoggedUser(dto);
        return ResponseEntity.created(WebUtility.getLocation(created.id())).body(created);
    }

    @DeleteMapping(path = "/{id}")
    @Operation(
            tags = "Cars",
            summary = "API to delete a car from the logged user by id.",
            description = "Cars that don't belong to the logged user will not be deleted.",
            operationId = "delete-car"
    )
    public ResponseEntity<Void> deleteForLoggedUser(@PathVariable(name = "id") final Long id) {
        service.deleteForLoggedUser(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(
            path = "/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    @Operation(
            tags = "Cars",
            summary = "API to update a car from the logged user.",
            description = "Cars that don't belong to the logged user will not be updated.",
            operationId = "update-car"
    )
    @Parameter(
            name = "id",
            description = "The car id belonging to the logged user to be updated.",
            required = true,
            content = @Content(schema = @Schema(implementation = Long.class))
    )
    public ResponseEntity<CarDTO> updateForLoggedUser(@PathVariable(name = "id") final Long id,
                                                      @RequestBody @Valid UpdateCarDTO dto) {
        return ResponseEntity.ok(service.updateForLoggedUser(id, dto));
    }
}
