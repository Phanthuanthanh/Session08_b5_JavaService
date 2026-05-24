package com.example.b5.validation;

import static java.lang.annotation.ElementType.FIELD;
import static java.lang.annotation.ElementType.PARAMETER;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;

@Documented
@Constraint(validatedBy = MultipleOf100Validator.class)
@Target({FIELD, PARAMETER})
@Retention(RUNTIME)
public @interface MultipleOf100 {

    String message() default "must be a multiple of 100";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}

