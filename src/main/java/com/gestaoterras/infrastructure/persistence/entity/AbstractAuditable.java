package com.gestaoterras.infrastructure.persistence.entity;

import jakarta.persistence.Column;
import jakarta.persistence.MappedSuperclass;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import lombok.Getter;
import lombok.Setter;
import org.springframework.data.annotation.LastModifiedDate;

import java.time.Instant;

@MappedSuperclass
@Getter
@Setter
public abstract class AbstractAuditable extends AbstractCreatedAudit {

    @NotNull
    @LastModifiedDate
    @PastOrPresent
    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;
}


