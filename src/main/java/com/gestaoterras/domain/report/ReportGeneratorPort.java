package com.gestaoterras.domain.report;

import java.util.List;

public interface ReportGeneratorPort {

    ReportFormat format();

    ReportContent generate(ReportType reportType, List<? extends ReportRow> rows);
}

