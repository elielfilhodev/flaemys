package com.flaemysport.portfolio.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public final class ResourceNotFoundException {

    private ResourceNotFoundException() {
    }

    public static ResponseStatusException of(String message) {
        return new ResponseStatusException(HttpStatus.NOT_FOUND, message);
    }
}
