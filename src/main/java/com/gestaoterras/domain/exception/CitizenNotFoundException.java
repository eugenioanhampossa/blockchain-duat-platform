package com.gestaoterras.domain.exception;

import java.util.UUID;

public class CitizenNotFoundException extends DomainException {

    public CitizenNotFoundException(UUID citizenId) {
        super("Citizen not found with id: " + citizenId);
    }
}
