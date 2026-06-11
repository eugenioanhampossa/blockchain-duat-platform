package com.gestaoterras.common.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public final class MozambicanIdentityCardValidator implements ConstraintValidator<MozambicanIdentityCard, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value == null || value.isBlank() || ValidationPatterns.MOZAMBICAN_IDENTITY_CARD.matcher(value).matches();
    }
}
