package com.gestaoterras.domain.duat;

import org.springframework.data.domain.Pageable;

import java.time.Instant;

public record DuatSearchCriteria(String nomeTitular,
                                 Long numeroDuat,
                                 String provincia,
                                 String distrito,
                                 String bairro,
                                 String numeroTerreno,
                                 DuatStatus status,
                                 Instant createdFrom,
                                 Instant createdTo,
                                 Pageable pageable,
                                 boolean publicOnly) {
}

