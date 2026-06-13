package com.gestaoterras.application.duat;

import java.math.BigDecimal;
import java.util.UUID;

public record SubmitDuatCommand(UUID citizenId,
                                String duatNumber,
                                String province,
                                String district,
                                String neighborhood,
                                String block,
                                String landPlotNumber,
                                BigDecimal area,
                                String coordinates) {
}
