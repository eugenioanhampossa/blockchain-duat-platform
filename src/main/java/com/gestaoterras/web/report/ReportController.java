package com.gestaoterras.web.report;

import com.gestaoterras.application.report.ReportService;
import com.gestaoterras.domain.report.ReportContent;
import com.gestaoterras.domain.report.ReportFormat;
import com.gestaoterras.domain.report.ReportType;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

@RestController
@RequestMapping("/api/reports")
public class ReportController {

    private final ReportService reportService;

    public ReportController(ReportService reportService) {
        this.reportService = reportService;
    }

    @GetMapping("/duats")
    public ResponseEntity<byte[]> export(@RequestParam ReportType type,
                                         @RequestParam ReportFormat format,
                                         @RequestParam(required = false) UUID duatId) {
        ReportContent report = reportService.generate(type, format, duatId);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(report.contentType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment()
                        .filename(report.fileName(), StandardCharsets.UTF_8)
                        .build()
                        .toString())
                .body(report.bytes());
    }
}

