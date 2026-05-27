package com.gestaoterras.domain.duat;

import org.springframework.data.domain.Pageable;

import java.time.Instant;

public record DuatSearchCriteria(String ownerName,
                                 Long duatNumber,
                                 String province,
                                 String district,
                                 String neighborhood,
                                 String landPlotNumber,
                                 DuatStatus status,
                                 Instant createdFrom,
                                 Instant createdTo,
                                 Pageable pageable,
                                 boolean publicOnly) {
}
