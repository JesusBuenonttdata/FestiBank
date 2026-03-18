package com.festibank.microservicio_cuenta.anotacion.mayorDeEdad;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

import java.time.LocalDate;

public class MayorDeEdadValidator implements ConstraintValidator<MayorDeEdad, LocalDate> {

    @Override
    public boolean isValid(LocalDate fecha, ConstraintValidatorContext context) {

        if (fecha == null) return false;

        return !fecha.isAfter(LocalDate.now().minusYears(18));
    }
}
