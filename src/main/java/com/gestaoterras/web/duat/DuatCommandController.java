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
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "DUAT Commands", description = "DUAT submission and update operations")
@RequiredArgsConstructor
@Slf4j
public class DuatCommandController {

    private final DuatService duatService;
    private final DuatWebMapper mapper;

    @Operation(summary = "Submit a DUAT process", description = "Creates a new DUAT process in SUBMETIDO state.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "DUAT submitted successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid DUAT payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "Only TECNICO or SUPER_ADMIN can submit DUAT processes", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping(path = "/api/duats", consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ApiEnvelope<DuatResponse> submit(@Valid @RequestBody DuatRequest request,
                                            @Parameter(hidden = true) @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        log.info("Handling DUAT submit request actorId={}", principal.getId());
        return new ApiEnvelope<>(mapper.toResponse(duatService.submit(mapper.toSubmitCommand(request), principal.toActor())));
    }

    @Operation(summary = "Update a DUAT process", description = "Updates mutable DUAT details while respecting workflow permissions.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "DUAT updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid DUAT payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "403", description = "The user is not allowed to update this DUAT", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PutMapping(path = "/api/duats/{duatId}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiEnvelope<DuatResponse> update(@Parameter(description = "DUAT identifier") @PathVariable UUID duatId,
                                            @Valid @RequestBody DuatRequest request,
                                            @Parameter(hidden = true) @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        log.info("Handling DUAT update request duatId={} actorId={}", duatId, principal.getId());
        return new ApiEnvelope<>(mapper.toResponse(duatService.update(duatId, mapper.toUpdateCommand(request), principal.toActor())));
    }
}

