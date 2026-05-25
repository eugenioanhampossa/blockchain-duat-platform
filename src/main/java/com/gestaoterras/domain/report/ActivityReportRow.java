package com.gestaoterras.domain.report;

import java.time.Instant;

public record ActivityReportRow(long numeroDuat,
                                String action,
                                String previousState,
                                String newState,
                                String actorId,
                                String details,
                                Instant timestamp) implements ReportRow {
}

