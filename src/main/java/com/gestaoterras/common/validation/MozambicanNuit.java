package com.gestaoterras.common.validation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.*;

@Documented
@Target({ElementType.FIELD, ElementType.PARAMETER, ElementType.RECORD_COMPONENT, ElementType.METHOD, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Constraint(validatedBy = MozambicanNuitValidator.class)
public @interface MozambicanNuit {

    String message() default "must contain exactly 9 digits";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
