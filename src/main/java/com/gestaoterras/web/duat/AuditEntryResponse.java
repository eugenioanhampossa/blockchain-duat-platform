package com.gestaoterras.web.duat;

import com.gestaoterras.domain.audit.AuditAction;
import com.gestaoterras.domain.duat.DuatStatus;

import java.time.Instant;
import java.util.UUID;

public record AuditEntryResponse(UUID id,
                                 UUID duatId,
                                 UUID actorId,
                                 AuditAction action,
                                 DuatStatus previousState,
                                 DuatStatus newState,
                                 String details,
                                 Instant timestamp) {
}

