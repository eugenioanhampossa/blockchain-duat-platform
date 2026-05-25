package com.gestaoterras.domain.report;

import java.math.BigDecimal;
import java.time.Instant;

public record DuatReportRow(long numeroDuat,
                            String nomeTitular,
                            String provincia,
                            String distrito,
                            String bairro,
                            String numeroTerreno,
                            BigDecimal area,
                            String status,
                            Instant createdAt,
                            Instant updatedAt) implements ReportRow {
}

