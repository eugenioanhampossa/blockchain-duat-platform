package com.gestaoterras.domain.duat;

import org.springframework.data.domain.Pageable;

import java.time.Instant;
import java.util.UUID;

public record DuatSearchCriteria(String ownerName,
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
}
