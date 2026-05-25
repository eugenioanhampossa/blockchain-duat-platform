package com.gestaoterras.web.document;

import com.gestaoterras.application.common.Actor;
import com.gestaoterras.application.document.DocumentService;
import com.gestaoterras.application.document.DownloadedDocument;
import com.gestaoterras.domain.document.DocumentType;
import com.gestaoterras.infrastructure.security.AuthenticatedUserPrincipal;
import com.gestaoterras.web.common.ApiResponse;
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
public class DocumentController {

    private final DocumentService documentService;
    private final DocumentWebMapper mapper;

    public DocumentController(DocumentService documentService, DocumentWebMapper mapper) {
        this.documentService = documentService;
        this.mapper = mapper;
    }

    @PostMapping("/api/duats/{duatId}/documents")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<DocumentResponse> upload(@PathVariable UUID duatId,
                                                @RequestParam DocumentType documentType,
                                                @RequestParam MultipartFile file,
                                                @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        return new ApiResponse<>(mapper.toResponse(documentService.upload(duatId, documentType, file, principal.toActor())));
    }

    @GetMapping("/api/duats/{duatId}/documents")
    public ApiResponse<List<DocumentResponse>> list(@PathVariable UUID duatId) {
        return new ApiResponse<>(documentService.listByDuat(duatId).stream().map(mapper::toResponse).toList());
    }

    @GetMapping("/api/documents/{documentId}/download")
    public ResponseEntity<byte[]> download(@PathVariable UUID documentId,
                                           @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        Actor actor = principal == null ? null : principal.toActor();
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

