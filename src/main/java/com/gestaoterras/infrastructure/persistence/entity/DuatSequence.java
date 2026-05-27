package com.gestaoterras.infrastructure.persistence.entity;

import jakarta.persistence.Access;
import jakarta.persistence.AccessType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "duat_sequence")
@Access(AccessType.FIELD)
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
public class DuatSequence {

    @Id
    @NotBlank
    @Column(nullable = false, updatable = false, length = 50)
    private String name;

    @PositiveOrZero
    @Column(name = "last_value", nullable = false)
    private long lastValue;

    @Version
    @PositiveOrZero
    @Column(nullable = false)
    private long version;
}

