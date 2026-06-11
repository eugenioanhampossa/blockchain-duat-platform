package com.gestaoterras.common.validation;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public final class MozambicanNuitValidator implements ConstraintValidator<MozambicanNuit, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        return value == null || value.isBlank() || ValidationPatterns.MOZAMBICAN_NUIT.matcher(value).matches();
    }
}
