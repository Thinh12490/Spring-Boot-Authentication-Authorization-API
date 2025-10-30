package com.thinh.demo.validation.validator;

import com.thinh.demo.validation.annotation.BirthdayConstraint;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Slf4j
public class BirthdayValidator implements ConstraintValidator<BirthdayConstraint, LocalDate> {
    private int minAge;

    @Override
    public boolean isValid(LocalDate value, ConstraintValidatorContext context) {
        if (value == null) {
            return true;
        }

        long years = ChronoUnit.YEARS.between(value, LocalDate.now());
        log.info("in here");
        return years >= minAge;

    }

    @Override
    public void initialize(BirthdayConstraint constraintAnnotation) {
        ConstraintValidator.super.initialize(constraintAnnotation);
        minAge = constraintAnnotation.min();
        log.info("minAge: {}", minAge);
    }
}
