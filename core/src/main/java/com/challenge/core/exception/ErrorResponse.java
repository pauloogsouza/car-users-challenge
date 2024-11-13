package com.challenge.core.exception;

import java.io.Serializable;

public record ErrorResponse(String message, Integer errorCode) implements Serializable {

}
