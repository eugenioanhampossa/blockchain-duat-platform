package com.gestaoterras.web.report;

import com.gestaoterras.application.report.ReportService;
import com.gestaoterras.domain.report.ReportContent;
import com.gestaoterras.domain.report.ReportFormat;
import com.gestaoterras.domain.report.ReportType;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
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
@Tag(name = "Reports", description = "DUAT export endpoints for PDF and Excel reports")
@RequiredArgsConstructor
@Slf4j
public class ReportController {

    private final ReportService reportService;

    @Operation(summary = "Generate a DUAT report", description = "Exports approved, rejected, pending, or full activity history reports in PDF or Excel format.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Report generated successfully", content = @Content(mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE, schema = @Schema(type = "string", format = "binary"))),
            @ApiResponse(responseCode = "400", description = "Invalid report parameters", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Insufficient permissions", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found for activity history report", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/duats")
    public ResponseEntity<byte[]> export(
            @Parameter(description = "Type of report to generate", example = "APPROVED") @RequestParam ReportType type,
            @Parameter(description = "Export format", example = "PDF") @RequestParam ReportFormat format,
            @Parameter(description = "Target DUAT identifier when the report type is ACTIVITY_HISTORY") @RequestParam(required = false) UUID duatId) {
        log.info("Handling report export request type={} format={} duatId={}", type, format, duatId);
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
