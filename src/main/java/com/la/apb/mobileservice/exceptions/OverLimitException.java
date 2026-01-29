package com.la.apb.mobileservice.exceptions;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_MODIFIED)
public class OverLimitException extends RuntimeException {

    public OverLimitException(String message) {
        super(message);
    }

    public OverLimitException(String message, Throwable cause) {
        super(message, cause);
    }
}
