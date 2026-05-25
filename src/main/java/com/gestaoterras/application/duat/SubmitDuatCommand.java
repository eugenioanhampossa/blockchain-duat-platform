package com.gestaoterras.application.duat;

import java.math.BigDecimal;

public record SubmitDuatCommand(String nomeTitular,
                                String provincia,
                                String distrito,
                                String bairro,
                                String quarteirao,
                                String numeroTerreno,
                                BigDecimal area,
                                String coordenadas) {
}

