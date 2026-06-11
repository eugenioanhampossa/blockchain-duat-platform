package com.gestaoterras.domain.exception;

public class UniqueFieldConflictException extends DomainException {

    public UniqueFieldConflictException(String field, String value) {
        super("A record already exists with " + field + ": " + value);
    }
}
