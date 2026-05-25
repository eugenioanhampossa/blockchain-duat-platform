package com.gestaoterras.domain.exception;

public class UnauthorizedStateChangeException extends DomainException {

    public UnauthorizedStateChangeException(String message) {
        super(message);
    }
}

