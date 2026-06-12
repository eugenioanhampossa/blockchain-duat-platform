package com.gestaoterras.web.citizen;

import com.gestaoterras.application.citizen.CreateCitizenCommand;
import com.gestaoterras.application.citizen.UpdateCitizenCommand;
import com.gestaoterras.domain.citizen.Citizen;
import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface CitizenWebMapper {

    CreateCitizenCommand toCreateCommand(CitizenRequest request);

    UpdateCitizenCommand toUpdateCommand(CitizenRequest request);

    CitizenResponse toResponse(Citizen citizen);

    CitizenSummaryResponse toSummary(Citizen citizen);
}
