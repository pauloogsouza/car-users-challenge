package com.challenge.core.service;

import com.challenge.core.controller.dto.LoginDTO;
import com.challenge.core.enums.EApplicationError;
import com.challenge.core.exception.CarUsersException;
import com.challenge.core.security.TokenUtility;
import com.challenge.core.security.UserDetailsImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final TokenUtility tokenUtility;

    private final AuthenticationConfiguration configuration;

    public String authenticate(final LoginDTO dto) {
        try {
            UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(dto.getLogin(),
                dto.getPassword(), Collections.emptyList());

            AuthenticationManager manager = configuration.getAuthenticationManager();

            Authentication authentication = manager.authenticate(authToken);

            UserDetailsImpl impl = ((UserDetailsImpl) authentication.getPrincipal());

            return tokenUtility.generate(impl);
        } catch (Exception e) {
            throw new CarUsersException(EApplicationError.INVALID_USERNAME_PASSWORD);
        }
    }
}
