package com.gestaoterras.web.duat;

import com.gestaoterras.application.duat.DuatService;
import com.gestaoterras.domain.blockchain.BlockchainPort;
import com.gestaoterras.domain.duat.DuatStatus;
import com.gestaoterras.web.common.ApiEnvelope;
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
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "DUAT Queries", description = "DUAT read, search, audit history, and blockchain trace operations")
@RequiredArgsConstructor
@Slf4j
public class DuatQueryController {

    private final DuatService duatService;
    private final BlockchainPort blockchainPort;
    private final DuatWebMapper mapper;
    private final DuatRequestFactory requestFactory;

    @Operation(summary = "Get DUAT by identifier", description = "Returns the full details of a DUAT process.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "DUAT loaded successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/api/duats/{duatId}")
    public ApiEnvelope<DuatResponse> getById(@Parameter(description = "DUAT identifier") @PathVariable UUID duatId) {
        log.debug("Handling DUAT get-by-id request duatId={}", duatId);
        return new ApiEnvelope<>(mapper.toResponse(duatService.getById(duatId)));
    }

    @Operation(summary = "Search DUAT processes", description = "Searches DUAT processes using optional filters and pagination.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Search completed successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/api/duats")
    public ApiEnvelope<Page<DuatResponse>> search(
            @Parameter(description = "Filter by owner name", example = "Maria Silva") @RequestParam(required = false) String ownerName,
            @Parameter(description = "Filter by DUAT number", example = "1001") @RequestParam(required = false) Long duatNumber,
            @Parameter(description = "Filter by province", example = "Maputo") @RequestParam(required = false) String province,
            @Parameter(description = "Filter by district", example = "Boane") @RequestParam(required = false) String district,
            @Parameter(description = "Filter by neighborhood", example = "Matola Rio") @RequestParam(required = false) String neighborhood,
            @Parameter(description = "Filter by land plot number", example = "T-100") @RequestParam(required = false) String landPlotNumber,
            @Parameter(description = "Filter by DUAT status", example = "APROVADO") @RequestParam(required = false) DuatStatus status,
            @Parameter(description = "Filter results created after this UTC instant", example = "2026-05-01T00:00:00Z") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant createdFrom,
            @Parameter(description = "Filter results created before this UTC instant", example = "2026-05-31T23:59:59Z") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant createdTo,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.debug("Handling DUAT search request ownerName={} duatNumber={} status={} page={} size={}", ownerName, duatNumber, status, pageable.getPageNumber(), pageable.getPageSize());
        Page<DuatResponse> page = duatService.search(requestFactory.toSearchCriteria(ownerName, duatNumber, province, district, neighborhood, landPlotNumber, status, createdFrom, createdTo, pageable, false))
                .map(mapper::toResponse);
        return new ApiEnvelope<>(page);
    }

    @Operation(summary = "Public DUAT search", description = "Searches only public DUAT records available to citizens without authentication.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Public search completed successfully")
    })
    @GetMapping("/api/public/duats")
    public ApiEnvelope<Page<DuatResponse>> publicSearch(
            @Parameter(description = "Filter by owner name", example = "Maria Silva") @RequestParam(required = false) String ownerName,
            @Parameter(description = "Filter by DUAT number", example = "1001") @RequestParam(required = false) Long duatNumber,
            @Parameter(description = "Filter by province", example = "Maputo") @RequestParam(required = false) String province,
            @Parameter(description = "Filter by district", example = "Boane") @RequestParam(required = false) String district,
            @Parameter(description = "Filter by neighborhood", example = "Matola Rio") @RequestParam(required = false) String neighborhood,
            @Parameter(description = "Filter by land plot number", example = "T-100") @RequestParam(required = false) String landPlotNumber,
            @Parameter(description = "Filter results created after this UTC instant", example = "2026-05-01T00:00:00Z") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant createdFrom,
            @Parameter(description = "Filter results created before this UTC instant", example = "2026-05-31T23:59:59Z") @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) Instant createdTo,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.debug("Handling public DUAT search request ownerName={} duatNumber={} page={} size={}", ownerName, duatNumber, pageable.getPageNumber(), pageable.getPageSize());
        Page<DuatResponse> page = duatService.search(requestFactory.toSearchCriteria(ownerName, duatNumber, province, district, neighborhood, landPlotNumber, null, createdFrom, createdTo, pageable, true))
                .map(mapper::toResponse);
        return new ApiEnvelope<>(page);
    }

    @Operation(summary = "Check DUAT number availability", description = "Checks whether a DUAT number is already in use and supports excluding the current DUAT during update forms.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Availability check completed successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/api/duats/checkups/duat-number")
    public ApiEnvelope<DuatAvailabilityResponse> checkDuatNumberAvailability(
            @Parameter(description = "DUAT number to verify", example = "1001") @RequestParam long duatNumber,
            @Parameter(description = "Optional DUAT identifier to exclude from the uniqueness check", example = "7db486aa-1b4f-49b6-a009-cbe2c0e8f834") @RequestParam(required = false) UUID excludeId) {
        log.debug("Checking DUAT number availability duatNumber={} excludeId={}", duatNumber, excludeId);
        boolean available = duatService.isDuatNumberAvailable(duatNumber, excludeId);
        return new ApiEnvelope<>(new DuatAvailabilityResponse(
                "duatNumber",
                String.valueOf(duatNumber),
                available,
                available ? "DUAT number is available" : "DUAT number is already taken"
        ));
    }

    @Operation(summary = "Check NUIT availability", description = "Checks whether a NUIT is already in use and supports excluding the current DUAT during update forms.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Availability check completed successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/api/duats/checkups/nuit")
    public ApiEnvelope<DuatAvailabilityResponse> checkNuitAvailability(
            @Parameter(description = "NUIT to verify", example = "123456789") @RequestParam String nuit,
            @Parameter(description = "Optional DUAT identifier to exclude from the uniqueness check", example = "7db486aa-1b4f-49b6-a009-cbe2c0e8f834") @RequestParam(required = false) UUID excludeId) {
        log.debug("Checking NUIT availability nuit={} excludeId={}", nuit, excludeId);
        boolean available = duatService.isNuitAvailable(nuit, excludeId);
        return new ApiEnvelope<>(new DuatAvailabilityResponse(
                "nuit",
                nuit,
                available,
                available ? "NUIT is available" : "NUIT is already taken"
        ));
    }

    @Operation(summary = "Get DUAT audit history", description = "Returns the full relational audit trail for a DUAT process.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Audit history loaded successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/api/duats/{duatId}/audit")
    public ApiEnvelope<List<AuditEntryResponse>> history(@Parameter(description = "DUAT identifier") @PathVariable UUID duatId) {
        log.debug("Handling DUAT audit-history request duatId={}", duatId);
        return new ApiEnvelope<>(duatService.history(duatId).stream().map(mapper::toResponse).toList());
    }

    @Operation(summary = "Get DUAT blockchain trace", description = "Returns blockchain blocks recorded for critical DUAT operations.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Blockchain trace loaded successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/api/duats/{duatId}/blockchain")
    public ApiEnvelope<List<BlockResponse>> blockchain(@Parameter(description = "DUAT identifier") @PathVariable UUID duatId) {
        log.debug("Handling DUAT blockchain request duatId={}", duatId);
        return new ApiEnvelope<>(blockchainPort.findByDuatId(duatId).stream().map(mapper::toResponse).toList());
    }
}

