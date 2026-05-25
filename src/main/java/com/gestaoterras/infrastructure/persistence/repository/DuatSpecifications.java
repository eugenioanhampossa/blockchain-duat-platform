package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.domain.duat.DuatSearchCriteria;
import com.gestaoterras.domain.duat.DuatStatus;
import com.gestaoterras.infrastructure.persistence.entity.DuatJpaEntity;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;

public final class DuatSpecifications {

    private DuatSpecifications() {
    }

    public static Specification<DuatJpaEntity> from(DuatSearchCriteria criteria) {
        return Specification.where(likeIfPresent("nomeTitular", criteria.nomeTitular()))
                .and(equalsIfPresent("numeroDuat", criteria.numeroDuat()))
                .and(likeIfPresent("provincia", criteria.provincia()))
                .and(likeIfPresent("distrito", criteria.distrito()))
                .and(likeIfPresent("bairro", criteria.bairro()))
                .and(likeIfPresent("numeroTerreno", criteria.numeroTerreno()))
                .and(equalsIfPresent("status", criteria.status()))
                .and(greaterThanOrEqualIfPresent(criteria.createdFrom()))
                .and(lessThanOrEqualIfPresent(criteria.createdTo()))
                .and(publicVisibility(criteria.publicOnly()));
    }

    private static Specification<DuatJpaEntity> likeIfPresent(String field, String value) {
        return (root, query, builder) -> value == null || value.isBlank()
                ? null
                : builder.like(builder.lower(root.get(field)), '%' + value.toLowerCase() + '%');
    }

    private static Specification<DuatJpaEntity> equalsIfPresent(String field, Object value) {
        return (root, query, builder) -> value == null ? null : builder.equal(root.get(field), value);
    }

    private static Specification<DuatJpaEntity> greaterThanOrEqualIfPresent(java.time.Instant value) {
        return (root, query, builder) -> value == null ? null : builder.greaterThanOrEqualTo(root.get("createdAt"), value);
    }

    private static Specification<DuatJpaEntity> lessThanOrEqualIfPresent(java.time.Instant value) {
        return (root, query, builder) -> value == null ? null : builder.lessThanOrEqualTo(root.get("createdAt"), value);
    }

    private static Specification<DuatJpaEntity> publicVisibility(boolean publicOnly) {
        return (root, query, builder) -> !publicOnly
                ? null
                : root.get("status").in(List.of(DuatStatus.APROVADO, DuatStatus.FINALIZADO, DuatStatus.ACTUALIZADO));
    }
}

