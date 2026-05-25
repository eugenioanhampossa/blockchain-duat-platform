package com.gestaoterras.domain.audit;

import com.gestaoterras.domain.duat.DuatStatus;

import java.time.Instant;
import java.util.UUID;

public class AuditEntry {

    private UUID id;
    private UUID duatId;
    private UUID actorId;
    private AuditAction action;
    private DuatStatus previousState;
    private DuatStatus newState;
    private String details;
    private Instant timestamp;

    public AuditEntry(UUID id,
                      UUID duatId,
                      UUID actorId,
                      AuditAction action,
                      DuatStatus previousState,
                      DuatStatus newState,
                      String details,
                      Instant timestamp) {
        this.id = id;
        this.duatId = duatId;
        this.actorId = actorId;
        this.action = action;
        this.previousState = previousState;
        this.newState = newState;
        this.details = details;
        this.timestamp = timestamp;
    }

    public static AuditEntry create(UUID duatId,
                                    UUID actorId,
                                    AuditAction action,
                                    DuatStatus previousState,
                                    DuatStatus newState,
                                    String details) {
        return new AuditEntry(UUID.randomUUID(), duatId, actorId, action, previousState, newState, details, Instant.now());
    }

    public UUID getId() {
        return id;
    }

    public UUID getDuatId() {
        return duatId;
    }

    public UUID getActorId() {
        return actorId;
    }

    public AuditAction getAction() {
        return action;
    }

    public DuatStatus getPreviousState() {
        return previousState;
    }

    public DuatStatus getNewState() {
        return newState;
    }

    public String getDetails() {
        return details;
    }

    public Instant getTimestamp() {
        return timestamp;
    }
}

