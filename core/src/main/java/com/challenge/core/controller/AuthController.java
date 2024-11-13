package com.challenge.core.controller;

import com.challenge.core.controller.dto.LoginDTO;
import com.challenge.core.service.AuthenticationService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/signin")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationService service;

    @PostMapping(
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE
    )
    public ResponseEntity<String> singIn(@RequestBody @Valid final LoginDTO dto) {
        return ResponseEntity.ok(service.authenticate(dto));
    }
}
