package com.challenge.core.security;

import com.challenge.core.enums.EApplicationError;
import com.challenge.core.exception.ErrorResponse;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.log4j.Log4j2;
import org.springframework.http.MediaType;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.oauth2.server.resource.InvalidBearerTokenException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.concurrent.atomic.AtomicReference;

import static com.challenge.core.enums.EApplicationError.INVALID_TOKEN;
import static com.challenge.core.enums.EApplicationError.TOKEN_EXPIRED;

@Component
@Log4j2
public class AppAuthEntryPoint implements AuthenticationEntryPoint {

    private static final String EXPIRED_KEYWORD = "expired";

    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException exception)
            throws IOException {
        log.error(exception.getMessage());

        AtomicReference<EApplicationError> error = new AtomicReference<>(EApplicationError.TOKEN_NOT_SENT);

        if (exception instanceof InvalidBearerTokenException e) {
            error.set(e.getMessage().contains(EXPIRED_KEYWORD) ? TOKEN_EXPIRED : INVALID_TOKEN);
        }

        EApplicationError handledError = error.get();

        response.setStatus(handledError.getStatus().value());

        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        ErrorResponse errorResponse = new ErrorResponse(handledError.getMessage(), handledError.getErrorCode());

        response.getWriter().write(new ObjectMapper().writeValueAsString(errorResponse));
    }
}
