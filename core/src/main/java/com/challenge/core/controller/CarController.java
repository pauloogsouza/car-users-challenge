package com.challenge.core.controller;

import com.challenge.core.controller.dto.CarDTO;
import com.challenge.core.controller.dto.CreateCarDTO;
import com.challenge.core.controller.dto.UpdateCarDTO;
import com.challenge.core.service.CarService;
import com.challenge.core.util.WebUtility;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService service;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<CarDTO>> findAllByLoggedUser() {
        return ResponseEntity.ok(service.findAllByLoggedUser());
    }

    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CarDTO> findByIdForLoggedUser(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(service.findByIdForLoggedUser(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CarDTO> createForLoggedUser(@RequestBody @Valid CreateCarDTO dto) {
        final var created = service.createForLoggedUser(dto);
        return ResponseEntity.created(WebUtility.getLocation(created.id())).body(created);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> deleteForLoggedUser(@PathVariable(name = "id") final Long id) {
        service.deleteForLoggedUser(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(
            path = "/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<CarDTO> updateForLoggedUser(@PathVariable(name = "id") final Long id,
                                                      @RequestBody @Valid UpdateCarDTO dto) {
        return ResponseEntity.ok(service.updateForLoggedUser(id, dto));
    }
}
