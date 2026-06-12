package com.gestaoterras.web.citizen;

import com.gestaoterras.application.citizen.CitizenService;
import com.gestaoterras.domain.citizen.CitizenSearchCriteria;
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
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping(path = "/api/citizens", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Citizens", description = "Citizen management and uniqueness check operations")
@RequiredArgsConstructor
@Slf4j
public class CitizenController {

    private final CitizenService citizenService;
    private final CitizenWebMapper mapper;

    @Operation(summary = "Create a citizen", description = "Creates a citizen that can be referenced by one or more DUAT processes.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Citizen created successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid citizen payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Citizen unique fields already exist", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ApiEnvelope<CitizenResponse> create(@Valid @RequestBody CitizenRequest request) {
        log.info("Handling citizen create request nuit={}", request.nuit());
        return new ApiEnvelope<>(mapper.toResponse(citizenService.create(mapper.toCreateCommand(request))));
    }

    @Operation(summary = "Update a citizen", description = "Updates an existing citizen while enforcing unique NUIT and identity card values.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Citizen updated successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid citizen payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Citizen not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "409", description = "Citizen unique fields already exist", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PutMapping(path = "/{citizenId}", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ApiEnvelope<CitizenResponse> update(@Parameter(description = "Citizen identifier") @PathVariable UUID citizenId,
                                               @Valid @RequestBody CitizenRequest request) {
        log.info("Handling citizen update request citizenId={}", citizenId);
        return new ApiEnvelope<>(mapper.toResponse(citizenService.update(citizenId, mapper.toUpdateCommand(request))));
    }

    @Operation(summary = "Get citizen by identifier", description = "Returns a citizen by its identifier.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Citizen loaded successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Citizen not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/{citizenId}")
    public ApiEnvelope<CitizenResponse> getById(@Parameter(description = "Citizen identifier") @PathVariable UUID citizenId) {
        log.debug("Handling citizen get-by-id request citizenId={}", citizenId);
        return new ApiEnvelope<>(mapper.toResponse(citizenService.getById(citizenId)));
    }

    @Operation(summary = "Search citizens", description = "Searches citizens using optional filters and pagination.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Citizen search completed successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping
    public ApiEnvelope<Page<CitizenResponse>> search(
            @Parameter(description = "Filter by citizen full name", example = "Maria Silva") @RequestParam(required = false) String fullName,
            @Parameter(description = "Filter by NUIT", example = "123456789") @RequestParam(required = false) String nuit,
            @Parameter(description = "Filter by identity card", example = "123456789012A") @RequestParam(required = false) String identityCard,
            @ParameterObject @PageableDefault(size = 20) Pageable pageable) {
        log.debug("Handling citizen search request fullName={} nuit={}", fullName, nuit);
        Page<CitizenResponse> page = citizenService.search(new CitizenSearchCriteria(fullName, nuit, identityCard, pageable))
                .map(mapper::toResponse);
        return new ApiEnvelope<>(page);
    }

    @Operation(summary = "Check citizen NUIT availability", description = "Checks whether a citizen NUIT is already in use and supports excluding the current citizen during update forms.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Availability check completed successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/checkups/nuit")
    public ApiEnvelope<CitizenAvailabilityResponse> checkNuitAvailability(
            @Parameter(description = "NUIT to verify", example = "123456789") @RequestParam String nuit,
            @Parameter(description = "Optional citizen identifier to exclude from the uniqueness check", example = "7db486aa-1b4f-49b6-a009-cbe2c0e8f834") @RequestParam(required = false) UUID excludeId) {
        boolean available = citizenService.isNuitAvailable(nuit, excludeId);
        return new ApiEnvelope<>(new CitizenAvailabilityResponse(
                "nuit",
                nuit,
                available,
                available ? "NUIT is available" : "NUIT is already taken"
        ));
    }

    @Operation(summary = "Check citizen identity card availability", description = "Checks whether a citizen identity card is already in use and supports excluding the current citizen during update forms.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Availability check completed successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/checkups/identity-card")
    public ApiEnvelope<CitizenAvailabilityResponse> checkIdentityCardAvailability(
            @Parameter(description = "Identity card to verify", example = "123456789012A") @RequestParam String identityCard,
            @Parameter(description = "Optional citizen identifier to exclude from the uniqueness check", example = "7db486aa-1b4f-49b6-a009-cbe2c0e8f834") @RequestParam(required = false) UUID excludeId) {
        boolean available = citizenService.isIdentityCardAvailable(identityCard, excludeId);
        return new ApiEnvelope<>(new CitizenAvailabilityResponse(
                "identityCard",
                identityCard,
                available,
                available ? "Identity card is available" : "Identity card is already taken"
        ));
    }
}
