package com.gestaoterras.domain.report;

import java.math.BigDecimal;
import java.time.Instant;

public record DuatReportRow(String duatNumber,
                            String ownerName,
                            String province,
                            String district,
                            String neighborhood,
                            String landPlotNumber,
                            BigDecimal area,
                            String status,
                            Instant createdAt,
                            Instant updatedAt) implements ReportRow {
}
