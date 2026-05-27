package com.gestaoterras.web.duat;

import com.gestaoterras.application.duat.DuatService;
import com.gestaoterras.infrastructure.security.AuthenticatedUserPrincipal;
import com.gestaoterras.web.common.ApiEnvelope;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "DUAT Workflow", description = "DUAT workflow state transition operations")
@RequiredArgsConstructor
@Slf4j
public class DuatWorkflowController {

    private final DuatService duatService;
    private final DuatWebMapper mapper;
    private final DuatRequestFactory requestFactory;

    @Operation(summary = "Start DUAT analysis", description = "Moves a DUAT process from SUBMETIDO to EM_ANALISE.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "DUAT moved to analysis"),
            @ApiResponse(responseCode = "400", description = "Invalid state transition or payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Only SUPERVISOR or SUPER_ADMIN can start analysis", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping(path = "/api/duats/{duatId}/analysis", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiEnvelope<DuatResponse> startAnalysis(@Parameter(description = "DUAT identifier") @PathVariable UUID duatId,
                                                   @Valid @RequestBody(required = false) DuatStateChangeRequest request,
                                                   @Parameter(hidden = true) @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        log.info("Handling DUAT start-analysis request duatId={} actorId={}", duatId, principal.getId());
        return new ApiEnvelope<>(mapper.toResponse(duatService.startAnalysis(duatId, requestFactory.toStateChangeCommand(request), principal.toActor())));
    }

    @Operation(summary = "Approve a DUAT process", description = "Moves a DUAT process to APROVADO.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "DUAT approved successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid state transition or payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Only SUPERVISOR or SUPER_ADMIN can approve DUAT processes", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping(path = "/api/duats/{duatId}/approve", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiEnvelope<DuatResponse> approve(@Parameter(description = "DUAT identifier") @PathVariable UUID duatId,
                                             @Valid @RequestBody(required = false) DuatStateChangeRequest request,
                                             @Parameter(hidden = true) @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        log.info("Handling DUAT approve request duatId={} actorId={}", duatId, principal.getId());
        return new ApiEnvelope<>(mapper.toResponse(duatService.approve(duatId, requestFactory.toStateChangeCommand(request), principal.toActor())));
    }

    @Operation(summary = "Reject a DUAT process", description = "Moves a DUAT process to REJEITADO.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "DUAT rejected successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid state transition or payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Only SUPERVISOR or SUPER_ADMIN can reject DUAT processes", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping(path = "/api/duats/{duatId}/reject", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiEnvelope<DuatResponse> reject(@Parameter(description = "DUAT identifier") @PathVariable UUID duatId,
                                            @Valid @RequestBody(required = false) DuatStateChangeRequest request,
                                            @Parameter(hidden = true) @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        log.info("Handling DUAT reject request duatId={} actorId={}", duatId, principal.getId());
        return new ApiEnvelope<>(mapper.toResponse(duatService.reject(duatId, requestFactory.toStateChangeCommand(request), principal.toActor())));
    }

    @Operation(summary = "Request DUAT correction", description = "Moves a DUAT process to PENDENTE_DE_CORRECCAO.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "DUAT moved to correction state"),
            @ApiResponse(responseCode = "400", description = "Invalid state transition or payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Only SUPERVISOR or SUPER_ADMIN can request DUAT corrections", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping(path = "/api/duats/{duatId}/correction", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiEnvelope<DuatResponse> requestCorrection(@Parameter(description = "DUAT identifier") @PathVariable UUID duatId,
                                                       @Valid @RequestBody(required = false) DuatStateChangeRequest request,
                                                       @Parameter(hidden = true) @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        log.info("Handling DUAT correction request duatId={} actorId={}", duatId, principal.getId());
        return new ApiEnvelope<>(mapper.toResponse(duatService.requestCorrection(duatId, requestFactory.toStateChangeCommand(request), principal.toActor())));
    }

    @Operation(summary = "Finalize a DUAT process", description = "Moves a DUAT process to FINALIZADO.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "DUAT finalized successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid state transition or payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Only SUPERVISOR or SUPER_ADMIN can finalize DUAT processes", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping(path = "/api/duats/{duatId}/finalize", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiEnvelope<DuatResponse> finalizeProcess(@Parameter(description = "DUAT identifier") @PathVariable UUID duatId,
                                                     @Valid @RequestBody(required = false) DuatStateChangeRequest request,
                                                     @Parameter(hidden = true) @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        log.info("Handling DUAT finalize request duatId={} actorId={}", duatId, principal.getId());
        return new ApiEnvelope<>(mapper.toResponse(duatService.finalizeProcess(duatId, requestFactory.toStateChangeCommand(request), principal.toActor())));
    }
}

