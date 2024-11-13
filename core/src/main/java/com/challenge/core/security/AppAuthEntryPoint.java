package com.challenge.core.security;

import com.challenge.core.enums.EApplicationError;
import com.challenge.core.exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AppAuthEntryPoint implements AuthenticationEntryPoint {

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response,
                         AuthenticationException authException) throws IOException {
        var tokenNotSent = EApplicationError.TOKEN_NOT_SENT;
        response.setStatus(tokenNotSent.getStatus().value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        ErrorResponse error = new ErrorResponse(tokenNotSent.getMessage(), tokenNotSent.getErrorCode());
        response.getWriter().write(new ObjectMapper().writeValueAsString(error));
    }
}
