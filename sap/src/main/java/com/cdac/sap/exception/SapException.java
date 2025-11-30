package com.cdac.sap.exception;

import org.springframework.http.HttpStatus;

public class SapException extends RuntimeException {

    private final HttpStatus status;

    public SapException(HttpStatus status, String message) {
        super(message);
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}



