package com.gestaoterras.infrastructure.report;

import com.gestaoterras.domain.report.ActivityReportRow;
import com.gestaoterras.domain.report.DuatReportRow;
import com.gestaoterras.domain.report.ReportContent;
import com.gestaoterras.domain.report.ReportFormat;
import com.gestaoterras.domain.report.ReportGeneratorPort;
import com.gestaoterras.domain.report.ReportRow;
import com.gestaoterras.domain.report.ReportType;
import com.lowagie.text.Document;
import com.lowagie.text.DocumentException;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
@Slf4j
public class PdfReportGenerator implements ReportGeneratorPort {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_INSTANT;

    @Override
    public ReportFormat format() {
        return ReportFormat.PDF;
    }

    @Override
    public ReportContent generate(ReportType reportType, List<? extends ReportRow> rows) {
        try (ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            Document document = new Document();
            PdfWriter.getInstance(document, outputStream);
            document.open();
            document.add(new Paragraph(reportType.name(), FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16)));
            document.add(new Paragraph(" "));
            document.add(buildTable(rows));
            document.close();
            log.debug("Generated PDF report type={} rows={}", reportType, rows.size());
            return new ReportContent(reportType.name().toLowerCase() + ".pdf", "application/pdf", outputStream.toByteArray());
        } catch (DocumentException | java.io.IOException ex) {
            log.error("Failed to generate PDF report type={}", reportType, ex);
            throw new IllegalStateException("Failed to generate PDF report", ex);
        }
    }

    private PdfPTable buildTable(List<? extends ReportRow> rows) {
        if (rows.isEmpty() || rows.getFirst() instanceof DuatReportRow) {
            PdfPTable table = new PdfPTable(10);
            headers(table, "Número", "Titular", "Província", "Distrito", "Bairro", "Terreno", "Área", "Estado", "Criado", "Actualizado");
            rows.forEach(row -> {
                DuatReportRow duat = (DuatReportRow) row;
                values(table,
                        String.valueOf(duat.duatNumber()),
                        duat.ownerName(),
                        duat.province(),
                        duat.district(),
                        duat.neighborhood(),
                        duat.landPlotNumber(),
                        duat.area().toPlainString(),
                        duat.status(),
                        FORMATTER.format(duat.createdAt()),
                        FORMATTER.format(duat.updatedAt()));
            });
            return table;
        }

        PdfPTable table = new PdfPTable(7);
        headers(table, "Número", "Acção", "Anterior", "Novo", "Actor", "Detalhes", "Data");
        rows.forEach(row -> {
            ActivityReportRow activity = (ActivityReportRow) row;
            values(table,
                    String.valueOf(activity.duatNumber()),
                    activity.action(),
                    activity.previousState(),
                    activity.newState(),
                    activity.actorId(),
                    activity.details(),
                    FORMATTER.format(activity.timestamp()));
        });
        return table;
    }

    private void headers(PdfPTable table, String... headers) {
        for (String header : headers) {
            PdfPCell cell = new PdfPCell(new Phrase(header, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 11)));
            table.addCell(cell);
        }
    }

    private void values(PdfPTable table, String... values) {
        for (String value : values) {
            table.addCell(new Phrase(value == null ? "" : value));
        }
    }
}
