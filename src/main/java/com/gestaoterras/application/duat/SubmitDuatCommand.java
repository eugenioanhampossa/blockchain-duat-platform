package com.gestaoterras.application.duat;

import java.math.BigDecimal;

public record SubmitDuatCommand(String ownerName,
                                String nuit,
                                String identityCard,
                                String province,
                                String district,
                                String neighborhood,
                                String block,
                                String landPlotNumber,
                                BigDecimal area,
                                String coordinates) {
}
