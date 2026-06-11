package com.gestaoterras.web.duat;

import com.gestaoterras.domain.audit.AuditAction;
import com.gestaoterras.domain.duat.DuatStatus;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.UUID;

@Schema(name = "AuditEntryResponse", description = "Audit trail entry for a DUAT process")
public record AuditEntryResponse(

        @Schema(description = "Audit entry identifier")
        UUID id,

        @Schema(description = "Associated DUAT identifier")
        UUID duatId,

        @Schema(description = "Identifier of the actor who performed the action")
        UUID actorId,

        @Schema(description = "Audit action recorded", example = "APPROVE")
        AuditAction action,

        @Schema(description = "Previous DUAT state before the action", example = "EM_ANALISE")
        DuatStatus previousState,

        @Schema(description = "New DUAT state after the action", example = "APROVADO")
        DuatStatus newState,

        @Schema(description = "Free-text details captured for the action")
        String details,

        @Schema(description = "Audit event timestamp in UTC")
        Instant timestamp) {
}
