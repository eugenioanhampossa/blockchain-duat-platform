package com.gestaoterras.domain.citizen;

import lombok.Builder;
import lombok.Getter;

import java.time.Instant;
import java.util.UUID;

@Getter
@Builder(toBuilder = true)
public class Citizen {

    private UUID id;
    private String fullName;
    private String nuit;
    private String identityCard;
    private Instant createdAt;
    private Instant updatedAt;

    public static Citizen create(String fullName, String nuit, String identityCard) {
        Instant now = Instant.now();
        return Citizen.builder()
                .id(UUID.randomUUID())
                .fullName(fullName)
                .nuit(nuit)
                .identityCard(identityCard)
                .createdAt(now)
                .updatedAt(now)
                .build();
    }

    public void updateDetails(String fullName, String nuit, String identityCard) {
        this.fullName = fullName;
        this.nuit = nuit;
        this.identityCard = identityCard;
        this.updatedAt = Instant.now();
    }
}
