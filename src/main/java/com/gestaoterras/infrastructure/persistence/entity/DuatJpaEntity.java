package com.gestaoterras.infrastructure.persistence.entity;

import com.gestaoterras.domain.duat.DuatStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Version;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "duat")
public class DuatJpaEntity {

    @Id
    private UUID id;

    @Column(name = "numero_duat", nullable = false, unique = true)
    private long numeroDuat;

    @Column(name = "nome_titular", nullable = false)
    private String nomeTitular;

    @Column(nullable = false, length = 120)
    private String provincia;

    @Column(nullable = false, length = 120)
    private String distrito;

    @Column(nullable = false, length = 120)
    private String bairro;

    @Column(length = 120)
    private String quarteirao;

    @Column(name = "numero_terreno", nullable = false, length = 120)
    private String numeroTerreno;

    @Column(nullable = false, precision = 19, scale = 2)
    private BigDecimal area;

    @Column(nullable = false, length = 500)
    private String coordenadas;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 40)
    private DuatStatus status;

    @Column(name = "submitted_by", nullable = false)
    private UUID submittedBy;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Version
    @Column(nullable = false)
    private long version;

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public long getNumeroDuat() {
        return numeroDuat;
    }

    public void setNumeroDuat(long numeroDuat) {
        this.numeroDuat = numeroDuat;
    }

    public String getNomeTitular() {
        return nomeTitular;
    }

    public void setNomeTitular(String nomeTitular) {
        this.nomeTitular = nomeTitular;
    }

    public String getProvincia() {
        return provincia;
    }

    public void setProvincia(String provincia) {
        this.provincia = provincia;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getQuarteirao() {
        return quarteirao;
    }

    public void setQuarteirao(String quarteirao) {
        this.quarteirao = quarteirao;
    }

    public String getNumeroTerreno() {
        return numeroTerreno;
    }

    public void setNumeroTerreno(String numeroTerreno) {
        this.numeroTerreno = numeroTerreno;
    }

    public BigDecimal getArea() {
        return area;
    }

    public void setArea(BigDecimal area) {
        this.area = area;
    }

    public String getCoordenadas() {
        return coordenadas;
    }

    public void setCoordenadas(String coordenadas) {
        this.coordenadas = coordenadas;
    }

    public DuatStatus getStatus() {
        return status;
    }

    public void setStatus(DuatStatus status) {
        this.status = status;
    }

    public UUID getSubmittedBy() {
        return submittedBy;
    }

    public void setSubmittedBy(UUID submittedBy) {
        this.submittedBy = submittedBy;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Instant createdAt) {
        this.createdAt = createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Instant updatedAt) {
        this.updatedAt = updatedAt;
    }

    public long getVersion() {
        return version;
    }

    public void setVersion(long version) {
        this.version = version;
    }
}

