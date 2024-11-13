package com.challenge.core.exception;

import com.challenge.core.enums.EApplicationError;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionHandling {

    @ExceptionHandler(CarUsersException.class)
    ResponseEntity<ErrorResponse> handleCarUsersException(CarUsersException ex) {
        return ResponseEntity.status(ex.getStatus()).body(ex.toErrorResponse());
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<ErrorResponse> handleMethodArgumentNotValidException() {
        final var error = EApplicationError.MISSING_FIELDS;
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorResponse(error.getMessage(), error.getErrorCode()));
    }
}
