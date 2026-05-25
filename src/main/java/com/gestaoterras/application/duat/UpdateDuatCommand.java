package com.gestaoterras.application.duat;

import java.math.BigDecimal;

public record UpdateDuatCommand(String nomeTitular,
                                String provincia,
                                String distrito,
                                String bairro,
                                String quarteirao,
                                String numeroTerreno,
                                BigDecimal area,
                                String coordenadas) {
}

