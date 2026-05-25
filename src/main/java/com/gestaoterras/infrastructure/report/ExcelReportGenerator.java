package com.gestaoterras.infrastructure.report;

import com.gestaoterras.domain.report.ActivityReportRow;
import com.gestaoterras.domain.report.DuatReportRow;
import com.gestaoterras.domain.report.ReportContent;
import com.gestaoterras.domain.report.ReportFormat;
import com.gestaoterras.domain.report.ReportGeneratorPort;
import com.gestaoterras.domain.report.ReportRow;
import com.gestaoterras.domain.report.ReportType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.stereotype.Component;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

@Component
public class ExcelReportGenerator implements ReportGeneratorPort {

    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ISO_INSTANT;

    @Override
    public ReportFormat format() {
        return ReportFormat.EXCEL;
    }

    @Override
    public ReportContent generate(ReportType reportType, List<? extends ReportRow> rows) {
        try (XSSFWorkbook workbook = new XSSFWorkbook(); ByteArrayOutputStream outputStream = new ByteArrayOutputStream()) {
            Sheet sheet = workbook.createSheet(reportType.name());
            if (rows.isEmpty() || rows.getFirst() instanceof DuatReportRow) {
                createRow(sheet, 0, "Número", "Titular", "Província", "Distrito", "Bairro", "Terreno", "Área", "Estado", "Criado", "Actualizado");
                for (int index = 0; index < rows.size(); index++) {
                    DuatReportRow duat = (DuatReportRow) rows.get(index);
                    createRow(sheet, index + 1,
                            String.valueOf(duat.numeroDuat()),
                            duat.nomeTitular(),
                            duat.provincia(),
                            duat.distrito(),
                            duat.bairro(),
                            duat.numeroTerreno(),
                            duat.area().toPlainString(),
                            duat.status(),
                            FORMATTER.format(duat.createdAt()),
                            FORMATTER.format(duat.updatedAt()));
                }
            } else {
                createRow(sheet, 0, "Número", "Acção", "Anterior", "Novo", "Actor", "Detalhes", "Data");
                for (int index = 0; index < rows.size(); index++) {
                    ActivityReportRow activity = (ActivityReportRow) rows.get(index);
                    createRow(sheet, index + 1,
                            String.valueOf(activity.numeroDuat()),
                            activity.action(),
                            activity.previousState(),
                            activity.newState(),
                            activity.actorId(),
                            activity.details(),
                            FORMATTER.format(activity.timestamp()));
                }
            }
            for (int i = 0; i < sheet.getRow(0).getPhysicalNumberOfCells(); i++) {
                sheet.autoSizeColumn(i);
            }
            workbook.write(outputStream);
            return new ReportContent(reportType.name().toLowerCase() + ".xlsx", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", outputStream.toByteArray());
        } catch (IOException ex) {
            throw new IllegalStateException("Failed to generate Excel report", ex);
        }
    }

    private void createRow(Sheet sheet, int rowIndex, String... values) {
        Row row = sheet.createRow(rowIndex);
        for (int column = 0; column < values.length; column++) {
            row.createCell(column).setCellValue(values[column] == null ? "" : values[column]);
        }
    }
}

