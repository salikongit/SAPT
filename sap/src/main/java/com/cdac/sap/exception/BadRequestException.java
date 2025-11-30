package com.cdac.sap.exception;

import org.springframework.http.HttpStatus;

public class BadRequestException extends SapException {
    public BadRequestException(String message) {
        super(HttpStatus.BAD_REQUEST, message);
    }
}



