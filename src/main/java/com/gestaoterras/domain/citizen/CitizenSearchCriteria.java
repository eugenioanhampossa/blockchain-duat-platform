package com.gestaoterras.domain.citizen;

import org.springframework.data.domain.Pageable;

public record CitizenSearchCriteria(String fullName,
                                    String nuit,
                                    String identityCard,
                                    Pageable pageable) {
}
