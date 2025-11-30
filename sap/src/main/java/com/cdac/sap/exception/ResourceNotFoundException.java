package com.cdac.sap.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends SapException {
    public ResourceNotFoundException(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }
}



