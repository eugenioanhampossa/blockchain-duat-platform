package com.gestaoterras.web.duat;

import com.gestaoterras.application.common.Actor;
import com.gestaoterras.application.duat.ChangeDuatStateCommand;
import com.gestaoterras.application.duat.DuatService;
import com.gestaoterras.domain.blockchain.BlockchainPort;
import com.gestaoterras.domain.duat.DuatSearchCriteria;
import com.gestaoterras.domain.duat.DuatStatus;
import com.gestaoterras.infrastructure.security.AuthenticatedUserPrincipal;
import com.gestaoterras.web.common.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@RestController
public class DuatController {

    private final DuatService duatService;
    private final BlockchainPort blockchainPort;
    private final DuatWebMapper mapper;

    public DuatController(DuatService duatService, BlockchainPort blockchainPort, DuatWebMapper mapper) {
        this.duatService = duatService;
        this.blockchainPort = blockchainPort;
        this.mapper = mapper;
    }

    @PostMapping("/api/duats")
    @ResponseStatus(HttpStatus.CREATED)
    public ApiResponse<DuatResponse> submit(@Valid @RequestBody DuatRequest request,
                                            @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        return new ApiResponse<>(mapper.toResponse(duatService.submit(mapper.toSubmitCommand(request), principal.toActor())));
    }

    @PutMapping("/api/duats/{duatId}")
    public ApiResponse<DuatResponse> update(@PathVariable UUID duatId,
                                            @Valid @RequestBody DuatRequest request,
                                            @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        return new ApiResponse<>(mapper.toResponse(duatService.update(duatId, mapper.toUpdateCommand(request), principal.toActor())));
    }

    @PostMapping("/api/duats/{duatId}/analysis")
    public ApiResponse<DuatResponse> startAnalysis(@PathVariable UUID duatId,
                                                   @RequestBody(required = false) DuatStateChangeRequest request,
                                                   @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        return new ApiResponse<>(mapper.toResponse(duatService.startAnalysis(duatId, toCommand(request), principal.toActor())));
    }

    @PostMapping("/api/duats/{duatId}/approve")
    public ApiResponse<DuatResponse> approve(@PathVariable UUID duatId,
                                             @RequestBody(required = false) DuatStateChangeRequest request,
                                             @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        return new ApiResponse<>(mapper.toResponse(duatService.approve(duatId, toCommand(request), principal.toActor())));
    }

    @PostMapping("/api/duats/{duatId}/reject")
    public ApiResponse<DuatResponse> reject(@PathVariable UUID duatId,
                                            @RequestBody(required = false) DuatStateChangeRequest request,
                                            @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        return new ApiResponse<>(mapper.toResponse(duatService.reject(duatId, toCommand(request), principal.toActor())));
    }

    @PostMapping("/api/duats/{duatId}/correction")
    public ApiResponse<DuatResponse> requestCorrection(@PathVariable UUID duatId,
                                                       @RequestBody(required = false) DuatStateChangeRequest request,
                                                       @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        return new ApiResponse<>(mapper.toResponse(duatService.requestCorrection(duatId, toCommand(request), principal.toActor())));
    }

    @PostMapping("/api/duats/{duatId}/finalize")
    public ApiResponse<DuatResponse> finalizeProcess(@PathVariable UUID duatId,
                                                     @RequestBody(required = false) DuatStateChangeRequest request,
                                                     @AuthenticationPrincipal AuthenticatedUserPrincipal principal) {
        return new ApiResponse<>(mapper.toResponse(duatService.finalizeProcess(duatId, toCommand(request), principal.toActor())));
    }

    @GetMapping("/api/duats/{duatId}")
    public ApiResponse<DuatResponse> getById(@PathVariable UUID duatId) {
        return new ApiResponse<>(mapper.toResponse(duatService.getById(duatId)));
    }

    @GetMapping("/api/duats")
    public ApiResponse<Page<DuatResponse>> search(@RequestParam(required = false) String nomeTitular,
                                                  @RequestParam(required = false) Long numeroDuat,
                                                  @RequestParam(required = false) String provincia,
                                                  @RequestParam(required = false) String distrito,
                                                  @RequestParam(required = false) String bairro,
                                                  @RequestParam(required = false) String numeroTerreno,
                                                  @RequestParam(required = false) DuatStatus status,
                                                  @RequestParam(required = false) Instant createdFrom,
                                                  @RequestParam(required = false) Instant createdTo,
                                                  @PageableDefault(size = 20) Pageable pageable) {
        Page<DuatResponse> page = duatService.search(new DuatSearchCriteria(
                nomeTitular,
                numeroDuat,
                provincia,
                distrito,
                bairro,
                numeroTerreno,
                status,
                createdFrom,
                createdTo,
                pageable,
                false
        )).map(mapper::toResponse);
        return new ApiResponse<>(page);
    }

    @GetMapping("/api/public/duats")
    public ApiResponse<Page<DuatResponse>> publicSearch(@RequestParam(required = false) String nomeTitular,
                                                        @RequestParam(required = false) Long numeroDuat,
                                                        @RequestParam(required = false) String provincia,
                                                        @RequestParam(required = false) String distrito,
                                                        @RequestParam(required = false) String bairro,
                                                        @RequestParam(required = false) String numeroTerreno,
                                                        @RequestParam(required = false) Instant createdFrom,
                                                        @RequestParam(required = false) Instant createdTo,
                                                        @PageableDefault(size = 20) Pageable pageable) {
        Page<DuatResponse> page = duatService.search(new DuatSearchCriteria(
                nomeTitular,
                numeroDuat,
                provincia,
                distrito,
                bairro,
                numeroTerreno,
                null,
                createdFrom,
                createdTo,
                pageable,
                true
        )).map(mapper::toResponse);
        return new ApiResponse<>(page);
    }

    @GetMapping("/api/duats/{duatId}/audit")
    public ApiResponse<List<AuditEntryResponse>> history(@PathVariable UUID duatId) {
        return new ApiResponse<>(duatService.history(duatId).stream().map(mapper::toResponse).toList());
    }

    @GetMapping("/api/duats/{duatId}/blockchain")
    public ApiResponse<List<BlockResponse>> blockchain(@PathVariable UUID duatId) {
        return new ApiResponse<>(blockchainPort.findByDuatId(duatId).stream().map(mapper::toResponse).toList());
    }

    private ChangeDuatStateCommand toCommand(DuatStateChangeRequest request) {
        return new ChangeDuatStateCommand(request == null ? null : request.details());
    }
}

