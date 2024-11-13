package com.challenge.core.exception;

import com.challenge.core.enums.EApplicationError;
import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public class CarUsersException extends RuntimeException {

    private final Integer errorCode;

    private final HttpStatus status;

    public CarUsersException(EApplicationError error) {
        super(error.getMessage());
        this.errorCode = error.getErrorCode();
        this.status = error.getStatus();
    }

    public ErrorResponse toErrorResponse() {
        return new ErrorResponse(this.getMessage(), this.getErrorCode());
    }
}
