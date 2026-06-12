package com.gestaoterras.application.citizen;

public record UpdateCitizenCommand(String fullName,
                                   String nuit,
                                   String identityCard) {
}
