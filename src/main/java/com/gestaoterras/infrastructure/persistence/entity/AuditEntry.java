package com.gestaoterras.infrastructure.persistence.entity;

import com.gestaoterras.domain.audit.AuditAction;
import com.gestaoterras.domain.duat.DuatStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "audit_entry", indexes = {
        @Index(name = "idx_audit_duat_timestamp", columnList = "duat_id, timestamp"),
        @Index(name = "idx_audit_actor_id", columnList = "actor_id")
})
@Access(AccessType.FIELD)
@EntityListeners(AuditingEntityListener.class)
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(toBuilder = true)
public class AuditEntry {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "duat_id", nullable = false, updatable = false,
            foreignKey = @ForeignKey(name = "fk_audit_entry_duat"))
    private Duat duat;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "actor_id", nullable = false, updatable = false,
            foreignKey = @ForeignKey(name = "fk_audit_entry_actor_user"))
    private User actor;

    @NotNull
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

    @NotNull
    @CreatedDate
    @PastOrPresent
    @Column(nullable = false, updatable = false)
    private Instant timestamp;
}

