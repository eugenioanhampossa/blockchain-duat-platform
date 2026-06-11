package com.gestaoterras.infrastructure.persistence.entity;

import com.gestaoterras.domain.duat.DuatStatus;
import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.Index;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.persistence.Version;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "duat", indexes = {
        @Index(name = "idx_duat_status", columnList = "status"),
        @Index(name = "idx_duat_location", columnList = "provincia, distrito, bairro, numero_terreno"),
        @Index(name = "idx_duat_submitted_by", columnList = "submitted_by")
}, uniqueConstraints = {
        @UniqueConstraint(name = "uk_duat_numero_duat", columnNames = "numero_duat")
})
@Access(AccessType.FIELD)
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
public class Duat extends AbstractAuditable {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Positive
    @Column(name = "numero_duat", nullable = false, unique = true, updatable = false)
    private long duatNumber;

    @NotBlank
    @Size(max = 255)
    @Column(name = "nome_titular", nullable = false, length = 255)
    private String ownerName;

    @NotBlank
    @Size(max = 120)
    @Column(name = "provincia", nullable = false, length = 120)
    private String province;

    @NotBlank
    @Size(max = 120)
    @Column(name = "distrito", nullable = false, length = 120)
    private String district;

    @NotBlank
    @Size(max = 120)
    @Column(name = "bairro", nullable = false, length = 120)
    private String neighborhood;

    @Size(max = 120)
    @Column(name = "quarteirao", length = 120)
    private String block;

    @NotBlank
    @Size(max = 120)
    @Column(name = "numero_terreno", nullable = false, length = 120)
    private String landPlotNumber;

    @NotNull
    @DecimalMin("0.01")
    @Column(name = "area", nullable = false, precision = 19, scale = 2)
    private BigDecimal area;

    @NotBlank
    @Size(max = 5000)
    @Column(name = "coordenadas", nullable = false, length = 5000)
    private String coordinates;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private DuatStatus status;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "submitted_by", nullable = false, updatable = false,
            foreignKey = @ForeignKey(name = "fk_duat_submitted_by_user"))
    private User submittedByUser;

    @Version
    @PositiveOrZero
    @Column(nullable = false)
    private long version;
}

