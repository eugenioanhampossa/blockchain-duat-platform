package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.domain.citizen.CitizenSearchCriteria;
import com.gestaoterras.infrastructure.persistence.entity.Citizen;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public final class CitizenSpecifications {

    private CitizenSpecifications() {
    }

    public static Specification<Citizen> from(CitizenSearchCriteria criteria) {
        return Specification.allOf(List.of(
                likeIfPresent("fullName", criteria.fullName()),
                equalsIfPresent("nuit", criteria.nuit()),
                equalsIfPresent("identityCard", criteria.identityCard())
        ));
    }

    private static Specification<Citizen> likeIfPresent(String field, String value) {
        return (root, query, builder) -> value == null || value.isBlank()
                ? null
                : builder.like(builder.lower(root.get(field)), '%' + value.toLowerCase() + '%');
    }

    private static Specification<Citizen> equalsIfPresent(String field, String value) {
        return (root, query, builder) -> value == null || value.isBlank()
                ? null
                : builder.equal(root.get(field), value);
    }
}
