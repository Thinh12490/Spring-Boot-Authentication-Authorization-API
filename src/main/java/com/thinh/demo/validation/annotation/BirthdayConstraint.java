package com.thinh.demo.validation.annotation;

import com.thinh.demo.validation.validator.BirthdayValidator;
import jakarta.validation.Constraint;
import jakarta.validation.Payload;

import java.lang.annotation.Retention;
import java.lang.annotation.Target;

import static java.lang.annotation.ElementType.*;
import static java.lang.annotation.RetentionPolicy.RUNTIME;

@Target({ FIELD })
@Retention(RUNTIME)
@Constraint(validatedBy = { BirthdayValidator.class })
public @interface BirthdayConstraint {
    int min() default 18;

    String message() default "INVALID_BIRTHDAY";

    Class<?>[] groups() default { };

    Class<? extends Payload>[] payload() default { };
}
