package com.gestaoterras.infrastructure.persistence.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.*;

@Entity
@Table(name = "duat_sequence")
@Access(AccessType.FIELD)
@Getter
@Setter
@NoArgsConstructor(access = AccessLevel.PUBLIC)
@AllArgsConstructor(access = AccessLevel.PRIVATE)
@Builder(toBuilder = true)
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

