package com.gestaoterras.infrastructure.persistence.entity;

import com.gestaoterras.domain.audit.AuditAction;
import com.gestaoterras.domain.duat.DuatStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "audit_entry")
public class AuditEntryJpaEntity {

    @Id
    private UUID id;

    @Column(name = "duat_id", nullable = false)
    private UUID duatId;

    @Column(name = "actor_id", nullable = false)
    private UUID actorId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 60)
    private AuditAction action;

    @Enumerated(EnumType.STRING)
    @Column(name = "previous_state", length = 40)
    private DuatStatus previousState;

    @Enumerated(EnumType.STRING)
    @Column(name = "new_state", length = 40)
    private DuatStatus newState;

    @Column(columnDefinition = "text")
    private String details;

    @Column(nullable = false)
    private Instant timestamp;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public UUID getDuatId() {
        return duatId;
    }

    public void setDuatId(UUID duatId) {
        this.duatId = duatId;
    }

    public UUID getActorId() {
        return actorId;
    }

    public void setActorId(UUID actorId) {
        this.actorId = actorId;
    }

    public AuditAction getAction() {
        return action;
    }

    public void setAction(AuditAction action) {
        this.action = action;
    }

    public DuatStatus getPreviousState() {
        return previousState;
    }

    public void setPreviousState(DuatStatus previousState) {
        this.previousState = previousState;
    }

    public DuatStatus getNewState() {
        return newState;
    }

    public void setNewState(DuatStatus newState) {
        this.newState = newState;
    }

    public String getDetails() {
        return details;
    }

    public void setDetails(String details) {
        this.details = details;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(Instant timestamp) {
        this.timestamp = timestamp;
    }
}

