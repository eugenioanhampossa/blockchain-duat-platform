package com.gestaoterras.domain.duat;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

@Getter
@Builder(toBuilder = true)
public class Duat {

    private UUID id;
    private long duatNumber;
    private String ownerName;
    private String nuit;
    private String identityCard;
    private String province;
    private String district;
    private String neighborhood;
    private String block;
    private String landPlotNumber;
    private BigDecimal area;
    private String coordinates;
    private DuatStatus status;
    private UUID submittedBy;
    private Instant createdAt;
    private Instant updatedAt;
    private long version;

    public static Duat submit(long duatNumber,
                              String ownerName,
                              String nuit,
                              String identityCard,
                              String province,
                              String district,
                              String neighborhood,
                              String block,
                              String landPlotNumber,
                              BigDecimal area,
                              String coordinates,
                              UUID submittedBy) {
        Instant now = Instant.now();
        return Duat.builder()
                .id(UUID.randomUUID())
                .duatNumber(duatNumber)
                .ownerName(ownerName)
                .nuit(nuit)
                .identityCard(identityCard)
                .province(province)
                .district(district)
                .neighborhood(neighborhood)
                .block(block)
                .landPlotNumber(landPlotNumber)
                .area(area)
                .coordinates(coordinates)
                .status(DuatStatus.SUBMETIDO)
                .submittedBy(submittedBy)
                .createdAt(now)
                .updatedAt(now)
                .version(0L)
                .build();
    }

    public boolean isOwnedBy(UUID actorId) {
        return Objects.equals(submittedBy, actorId);
    }

    public boolean hasOwnerChanged(String newOwnerName) {
        return !Objects.equals(ownerName, newOwnerName);
    }

    public void updateDetails(String ownerName,
                              String nuit,
                              String identityCard,
                              String province,
                              String district,
                              String neighborhood,
                              String block,
                              String landPlotNumber,
                              BigDecimal area,
                              String coordinates) {
        this.ownerName = ownerName;
        this.nuit = nuit;
        this.identityCard = identityCard;
        this.province = province;
        this.district = district;
        this.neighborhood = neighborhood;
        this.block = block;
        this.landPlotNumber = landPlotNumber;
        this.area = area;
        this.coordinates = coordinates;
        this.updatedAt = Instant.now();
    }

    public void changeStatus(DuatStatus status) {
        this.status = status;
        this.updatedAt = Instant.now();
    }
}
