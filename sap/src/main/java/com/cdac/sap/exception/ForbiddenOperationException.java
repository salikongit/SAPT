package com.cdac.sap.exception;

import org.springframework.http.HttpStatus;

public class ForbiddenOperationException extends SapException {
    public ForbiddenOperationException(String message) {
        super(HttpStatus.FORBIDDEN, message);
    }
}



