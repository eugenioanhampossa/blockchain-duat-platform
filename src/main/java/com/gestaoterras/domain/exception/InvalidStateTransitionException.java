package com.gestaoterras.domain.exception;

import com.gestaoterras.domain.duat.DuatAction;
import com.gestaoterras.domain.duat.DuatStatus;

public class InvalidStateTransitionException extends DomainException {

    public InvalidStateTransitionException(DuatStatus currentStatus, DuatAction action) {
        super("Invalid transition from " + currentStatus + " using action " + action);
    }
}

