package com.gestaoterras.infrastructure.persistence.entity;

import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;

import java.util.UUID;

@Entity
@Table(name = "citizen", indexes = {
        @Index(name = "idx_citizen_full_name", columnList = "full_name")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uk_citizen_nuit", columnNames = "nuit"),
        @UniqueConstraint(name = "uk_citizen_identity_card", columnNames = "identity_card")
})
@Access(AccessType.FIELD)
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
@SuperBuilder(toBuilder = true)
public class Citizen extends AbstractAuditable {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @NotBlank
    @Size(max = 255)
    @Column(name = "full_name", nullable = false, length = 255)
    private String fullName;

    @Size(max = 9)
    @Column(name = "nuit", length = 9)
    private String nuit;

    @Size(max = 13)
    @Column(name = "identity_card", length = 13)
    private String identityCard;
}
