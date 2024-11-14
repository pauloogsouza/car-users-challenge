package com.challenge.core.controller;

import com.challenge.core.controller.dto.UserDTO;
import com.challenge.core.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/me")
@RequiredArgsConstructor
@Tag(name = "Profile")
public class ProfileController {

    private final UserService userService;

    @GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
    @Operation(
            tags = "Profile",
            summary = "API to find the logged user profile.",
            operationId = "find-profile"
    )
    public ResponseEntity<UserDTO> getLoggedUser() {
        return ResponseEntity.ok(userService.getLoggedUser());
    }
}
