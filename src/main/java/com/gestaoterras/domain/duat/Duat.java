package com.gestaoterras.domain.duat;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Objects;
import java.util.UUID;

public class Duat {

    private UUID id;
    private long numeroDuat;
    private String nomeTitular;
    private String provincia;
    private String distrito;
    private String bairro;
    private String quarteirao;
    private String numeroTerreno;
    private BigDecimal area;
    private String coordenadas;
    private DuatStatus status;
    private UUID submittedBy;
    private Instant createdAt;
    private Instant updatedAt;
    private long version;

    public Duat(UUID id,
                long numeroDuat,
                String nomeTitular,
                String provincia,
                String distrito,
                String bairro,
                String quarteirao,
                String numeroTerreno,
                BigDecimal area,
                String coordenadas,
                DuatStatus status,
                UUID submittedBy,
                Instant createdAt,
                Instant updatedAt,
                long version) {
        this.id = id;
        this.numeroDuat = numeroDuat;
        this.nomeTitular = nomeTitular;
        this.provincia = provincia;
        this.distrito = distrito;
        this.bairro = bairro;
        this.quarteirao = quarteirao;
        this.numeroTerreno = numeroTerreno;
        this.area = area;
        this.coordenadas = coordenadas;
        this.status = status;
        this.submittedBy = submittedBy;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.version = version;
    }

    public static Duat submit(long numeroDuat,
                              String nomeTitular,
                              String provincia,
                              String distrito,
                              String bairro,
                              String quarteirao,
                              String numeroTerreno,
                              BigDecimal area,
                              String coordenadas,
                              UUID submittedBy) {
        Instant now = Instant.now();
        return new Duat(
                UUID.randomUUID(),
                numeroDuat,
                nomeTitular,
                provincia,
                distrito,
                bairro,
                quarteirao,
                numeroTerreno,
                area,
                coordenadas,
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

    public long getNumeroDuat() {
        return numeroDuat;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public String getProvincia() {
        return provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public String getBairro() {
        return bairro;
    }

    public String getQuarteirao() {
        return quarteirao;
    }

    public String getNumeroTerreno() {
        return numeroTerreno;
    }

    public BigDecimal getArea() {
        return area;
    }

    public String getCoordenadas() {
        return coordenadas;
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

    public boolean hasOwnerChanged(String newOwner) {
        return !Objects.equals(nomeTitular, newOwner);
    }

    public void updateDetails(String nomeTitular,
                              String provincia,
                              String distrito,
                              String bairro,
                              String quarteirao,
                              String numeroTerreno,
                              BigDecimal area,
                              String coordenadas) {
        this.nomeTitular = nomeTitular;
        this.provincia = provincia;
        this.distrito = distrito;
        this.bairro = bairro;
        this.quarteirao = quarteirao;
        this.numeroTerreno = numeroTerreno;
        this.area = area;
        this.coordenadas = coordenadas;
        this.updatedAt = Instant.now();
    }

    public void changeStatus(DuatStatus status) {
        this.status = status;
        this.updatedAt = Instant.now();
    }
}

