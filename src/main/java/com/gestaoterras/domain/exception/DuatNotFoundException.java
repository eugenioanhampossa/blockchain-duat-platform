package com.gestaoterras.domain.exception;

import java.util.UUID;

public class DuatNotFoundException extends DomainException {

    public DuatNotFoundException(UUID duatId) {
        super("DUAT not found: " + duatId);
    }
}

