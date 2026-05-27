package com.gestaoterras.domain.duat;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Duat {

    private UUID id;
    private long duatNumber;
    private String ownerName;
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

    public Duat(UUID id,
                long duatNumber,
                String ownerName,
                String province,
                String district,
                String neighborhood,
                String block,
                String landPlotNumber,
                BigDecimal area,
                String coordinates,
                DuatStatus status,
                UUID submittedBy,
                Instant createdAt,
                Instant updatedAt,
                long version) {
        this.id = id;
        this.duatNumber = duatNumber;
        this.ownerName = ownerName;
        this.province = province;
        this.district = district;
        this.neighborhood = neighborhood;
        this.block = block;
        this.landPlotNumber = landPlotNumber;
        this.area = area;
        this.coordinates = coordinates;
        this.status = status;
        this.submittedBy = submittedBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.version = version;
    }

    public static Duat submit(long duatNumber,
                              String ownerName,
                              String province,
                              String district,
                              String neighborhood,
                              String block,
                              String landPlotNumber,
                              BigDecimal area,
                              String coordinates,
                              UUID submittedBy) {
        Instant now = Instant.now();
        return new Duat(
                UUID.randomUUID(),
                duatNumber,
                ownerName,
                province,
                district,
                neighborhood,
                block,
                landPlotNumber,
                area,
                coordinates,
                DuatStatus.SUBMETIDO,
                submittedBy,
                now,
                now,
                0L
        );
    }

    public UUID getId() {
        return id;
    }

    public long getDuatNumber() {
        return duatNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public String getProvince() {
        return province;
    }

    public String getDistrict() {
        return district;
    }

    public String getNeighborhood() {
        return neighborhood;
    }

    public String getBlock() {
        return block;
    }

    public String getLandPlotNumber() {
        return landPlotNumber;
    }

    public BigDecimal getArea() {
        return area;
    }

    public String getCoordinates() {
        return coordinates;
    }

    public DuatStatus getStatus() {
        return status;
    }

    public UUID getSubmittedBy() {
        return submittedBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public long getVersion() {
        return version;
    }

    public boolean isOwnedBy(UUID actorId) {
        return Objects.equals(submittedBy, actorId);
    }

    public boolean hasOwnerChanged(String newOwnerName) {
        return !Objects.equals(ownerName, newOwnerName);
    }

    public void updateDetails(String ownerName,
                              String province,
                              String district,
                              String neighborhood,
                              String block,
                              String landPlotNumber,
                              BigDecimal area,
                              String coordinates) {
        this.ownerName = ownerName;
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
