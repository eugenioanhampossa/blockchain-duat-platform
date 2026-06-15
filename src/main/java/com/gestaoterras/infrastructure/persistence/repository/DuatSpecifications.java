package com.gestaoterras.infrastructure.persistence.repository;

import com.gestaoterras.domain.duat.DuatSearchCriteria;
import com.gestaoterras.domain.duat.DuatStatus;
import com.gestaoterras.infrastructure.persistence.entity.Duat;
import org.springframework.data.jpa.domain.Specification;

import java.util.List;
import java.util.UUID;

public final class DuatSpecifications {

    private DuatSpecifications() {
    }

    public static Specification<Duat> from(DuatSearchCriteria criteria) {
        return Specification.allOf(List.of(
                likeCitizenNameIfPresent(criteria.ownerName()),
                equalsDuatNumberIfPresent(criteria.duatNumber()),
                likeIfPresent("province", criteria.province()),
                likeIfPresent("district", criteria.district()),
                likeIfPresent("neighborhood", criteria.neighborhood()),
                likeIfPresent("landPlotNumber", criteria.landPlotNumber()),
                equalsIfPresent("status", criteria.status()),
                equalsCitizenIdIfPresent(criteria.citizenId()),
                greaterThanOrEqualIfPresent(criteria.createdFrom()),
                lessThanOrEqualIfPresent(criteria.createdTo()),
                publicVisibility(criteria.publicOnly())
        ));
    }

    private static Specification<Duat> likeIfPresent(String field, String value) {
        return (root, query, builder) -> value == null || value.isBlank()
                ? null
                : builder.like(builder.lower(root.get(field)), '%' + value.toLowerCase() + '%');
    }

    private static Specification<Duat> likeCitizenNameIfPresent(String value) {
        return (root, query, builder) -> value == null || value.isBlank()
                ? null
                : builder.like(builder.lower(root.get("citizen").get("fullName")), '%' + value.toLowerCase() + '%');
    }

    private static Specification<Duat> equalsDuatNumberIfPresent(String duatNumber) {
        return (root, query, builder) -> duatNumber == null || duatNumber.isBlank()
                ? null
                : builder.equal(root.get("duatNumber"), duatNumber);
    }

    private static Specification<Duat> equalsIfPresent(String field, Object value) {
        return (root, query, builder) -> value == null ? null : builder.equal(root.get(field), value);
    }

    private static Specification<Duat> equalsCitizenIdIfPresent(UUID citizenId) {
        return (root, query, builder) -> citizenId == null
                ? null
                : builder.equal(root.get("citizen").get("id"), citizenId);
    }

    private static Specification<Duat> greaterThanOrEqualIfPresent(java.time.Instant value) {
        return (root, query, builder) -> value == null ? null : builder.greaterThanOrEqualTo(root.get("createdAt"), value);
    }

    private static Specification<Duat> lessThanOrEqualIfPresent(java.time.Instant value) {
        return (root, query, builder) -> value == null ? null : builder.lessThanOrEqualTo(root.get("createdAt"), value);
    }

    private static Specification<Duat> publicVisibility(boolean publicOnly) {
        return (root, query, builder) -> !publicOnly
                ? null
                : root.get("status").in(List.of(DuatStatus.APROVADO, DuatStatus.FINALIZADO, DuatStatus.ACTUALIZADO));
    }
}
