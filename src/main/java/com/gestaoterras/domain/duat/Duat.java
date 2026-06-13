package com.gestaoterras.domain.duat;

import com.gestaoterras.domain.citizen.Citizen;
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
    private String duatNumber;
    private Citizen citizen;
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

    public static Duat submit(String duatNumber,
                              Citizen citizen,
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
                .citizen(citizen)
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

    public boolean hasCitizenChanged(UUID citizenId) {
        return citizen == null || !Objects.equals(citizen.getId(), citizenId);
    }

    public void updateDetails(Citizen citizen,
                              String province,
                              String district,
                              String neighborhood,
                              String block,
                              String landPlotNumber,
                              BigDecimal area,
                              String coordinates) {
        this.citizen = citizen;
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
