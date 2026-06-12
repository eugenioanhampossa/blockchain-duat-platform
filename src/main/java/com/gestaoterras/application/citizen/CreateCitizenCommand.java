package com.gestaoterras.application.citizen;

public record CreateCitizenCommand(String fullName,
                                   String nuit,
                                   String identityCard) {
}
