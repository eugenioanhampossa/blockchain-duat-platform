package com.gestaoterras.web.document;

import com.gestaoterras.application.common.Actor;
import com.gestaoterras.application.document.DocumentService;
import com.gestaoterras.application.document.DownloadedDocument;
import com.gestaoterras.domain.document.DocumentType;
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
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping
@Tag(name = "Documents", description = "Upload, list, and download DUAT-related documents")
@RequiredArgsConstructor
@Slf4j
public class DocumentController {

    private final DocumentService documentService;
    private final DocumentWebMapper mapper;

    @Operation(summary = "Upload a document to a DUAT", description = "Stores a DUAT document and saves its metadata in the database.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Document uploaded successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid multipart payload", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @PostMapping(value = "/api/duats/{duatId}/documents", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
    @ResponseStatus(HttpStatus.CREATED)
    public ApiEnvelope<DocumentResponse> upload(
            @Parameter(description = "DUAT identifier") @PathVariable UUID duatId,
            @Parameter(description = "Classification of the uploaded document", example = "BI") @RequestParam DocumentType documentType,
            @Parameter(description = "Binary file to store", required = true, schema = @Schema(type = "string", format = "binary")) @RequestParam MultipartFile file,
            @Parameter(hidden = true) @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        log.info("Handling document upload request duatId={} documentType={} actorId={}", duatId, documentType, principal.getId());
        return new ApiEnvelope<>(mapper.toResponse(documentService.upload(duatId, documentType, file, principal.toActor())));
    }

    @Operation(summary = "List DUAT documents", description = "Returns metadata for all documents linked to a DUAT process.")
    @SecurityRequirement(name = "bearerAuth")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Documents loaded successfully"),
            @ApiResponse(responseCode = "401", description = "Authentication required", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "DUAT not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping(path = "/api/duats/{duatId}/documents", produces = MediaType.APPLICATION_JSON_VALUE)
    public ApiEnvelope<List<DocumentResponse>> list(@Parameter(description = "DUAT identifier") @PathVariable UUID duatId) {
        log.debug("Handling document list request duatId={}", duatId);
        return new ApiEnvelope<>(documentService.listByDuat(duatId).stream().map(mapper::toResponse).toList());
    }

    @Operation(summary = "Download a DUAT document", description = "Downloads a stored document. Approved and finalized DUAT documents can be downloaded publicly; other records require authentication.")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Document downloaded successfully", content = @Content(mediaType = MediaType.APPLICATION_OCTET_STREAM_VALUE, schema = @Schema(type = "string", format = "binary"))),
            @ApiResponse(responseCode = "403", description = "Download not allowed", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class))),
            @ApiResponse(responseCode = "404", description = "Document not found", content = @Content(schema = @Schema(implementation = com.gestaoterras.web.common.ErrorResponse.class)))
    })
    @GetMapping("/api/documents/{documentId}/download")
    public ResponseEntity<byte[]> download(@Parameter(description = "Document identifier") @PathVariable UUID documentId,
                                           @Parameter(hidden = true) @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        Actor actor = principal == null ? null : principal.toActor();
        log.info("Handling document download request documentId={} actorId={}", documentId, principal == null ? null : principal.getId());
        DownloadedDocument downloadedDocument = documentService.download(documentId, actor);
        return ResponseEntity.ok()
                .contentType(MediaType.parseMediaType(downloadedDocument.contentType()))
                .header(HttpHeaders.CONTENT_DISPOSITION, ContentDisposition.attachment()
                        .filename(downloadedDocument.originalFilename(), StandardCharsets.UTF_8)
                        .build()
                        .toString())
                .body(downloadedDocument.bytes());
    }
}
