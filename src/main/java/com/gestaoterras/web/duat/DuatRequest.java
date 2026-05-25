package com.gestaoterras.web.duat;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record DuatRequest(@NotBlank @Size(max = 255) String nomeTitular,
                          @NotBlank @Size(max = 120) String provincia,
                          @NotBlank @Size(max = 120) String distrito,
                          @NotBlank @Size(max = 120) String bairro,
                          @Size(max = 120) String quarteirao,
                          @NotBlank @Size(max = 120) String numeroTerreno,
                          @NotNull @DecimalMin("0.01") BigDecimal area,
                          @NotBlank @Size(max = 500) String coordenadas) {
}

