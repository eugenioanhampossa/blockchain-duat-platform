package com.gestaoterras.web.duat;

import com.gestaoterras.domain.duat.DuatStatus;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

public record DuatResponse(UUID id,
                           long numeroDuat,
                           String nomeTitular,
                           String provincia,
                           String distrito,
                           String bairro,
                           String quarteirao,
                           String numeroTerreno,
                           BigDecimal area,
                           String coordenadas,
                           DuatStatus status,
                           UUID submittedBy,
                           Instant createdAt,
                           Instant updatedAt) {
}

