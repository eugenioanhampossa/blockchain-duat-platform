package com.gestaoterras.domain.duat;

public enum DuatStatus {
    SUBMETIDO,
    EM_ANALISE,
    APROVADO,
    REJEITADO,
    PENDENTE_DE_CORRECCAO,
    ACTUALIZADO,
    FINALIZADO;

    public boolean isPubliclyVisible() {
        return this == APROVADO || this == FINALIZADO || this == ACTUALIZADO;
    }
}

