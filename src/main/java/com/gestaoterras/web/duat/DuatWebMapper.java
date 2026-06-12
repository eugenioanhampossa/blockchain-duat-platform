package com.gestaoterras.web.duat;

import com.gestaoterras.application.duat.SubmitDuatCommand;
import com.gestaoterras.application.duat.UpdateDuatCommand;
import com.gestaoterras.domain.audit.AuditEntry;
import com.gestaoterras.domain.blockchain.Block;
import com.gestaoterras.domain.citizen.Citizen;
import com.gestaoterras.domain.duat.Duat;
import com.gestaoterras.web.citizen.CitizenSummaryResponse;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface DuatWebMapper {

    SubmitDuatCommand toSubmitCommand(DuatRequest request);

    UpdateDuatCommand toUpdateCommand(DuatRequest request);

    DuatResponse toResponse(Duat duat);

    CitizenSummaryResponse toCitizenSummary(Citizen citizen);

    AuditEntryResponse toResponse(AuditEntry auditEntry);

    BlockResponse toResponse(Block block);
}

