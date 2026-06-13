package com.gestaoterras.web.duat;

import com.gestaoterras.application.duat.ChangeDuatStateCommand;
import com.gestaoterras.domain.duat.DuatSearchCriteria;
import com.gestaoterras.domain.duat.DuatStatus;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
public class DuatRequestFactory {

    public ChangeDuatStateCommand toStateChangeCommand(DuatStateChangeRequest request) {
        return new ChangeDuatStateCommand(request == null ? null : request.details());
    }

    public DuatSearchCriteria toSearchCriteria(String ownerName,
                                               String duatNumber,
                                               String province,
                                               String district,
                                               String neighborhood,
                                               String landPlotNumber,
                                               DuatStatus status,
                                               UUID citizenId,
                                               Instant createdFrom,
                                               Instant createdTo,
                                               Pageable pageable,
                                               boolean publicOnly) {
        return new DuatSearchCriteria(ownerName, duatNumber, province, district, neighborhood, landPlotNumber, status, citizenId, createdFrom, createdTo, pageable, publicOnly);
    }
}

