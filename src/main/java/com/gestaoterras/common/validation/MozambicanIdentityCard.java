package com.gestaoterras.common.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD, ElementType.PARAMETER, ElementType.RECORD_COMPONENT, ElementType.METHOD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MozambicanIdentityCardValidator.class)
public @interface MozambicanIdentityCard {

    String message() default "must contain 12 digits followed by 1 letter";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
