package com.challenge.core.controller;

import com.challenge.core.controller.dto.CreateUserDTO;
import com.challenge.core.controller.dto.UpdateUserDTO;
import com.challenge.core.controller.dto.UserDTO;
import com.challenge.core.service.UserService;
import com.challenge.core.util.WebUtility;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService service;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<UserDTO>> findAll() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping(path = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UserDTO> findById(@PathVariable(name = "id") final Long id) {
        return ResponseEntity.ok(service.findById(id));
    }

    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<UserDTO> create(@RequestBody @Valid final CreateUserDTO dto) {
        final var created = service.create(dto);
        return ResponseEntity.created(WebUtility.getLocation(created.id())).body(created);
    }

    @DeleteMapping(path = "/{id}")
    public ResponseEntity<Void> delete(@PathVariable(name = "id") final Long id) {
        service.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PutMapping(
            path = "/{id}",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<UserDTO> update(@PathVariable(name = "id") final Long id,
                                          @RequestBody @Valid final UpdateUserDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }
}
