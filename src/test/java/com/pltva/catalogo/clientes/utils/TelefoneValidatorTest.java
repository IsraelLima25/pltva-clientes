package com.pltva.catalogo.clientes.utils;

import com.pltva.catalogo.clientes.utils.validators.TelefoneValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TelefoneValidatorTest {

    private TelefoneValidator validator;

    @BeforeEach
    void setUp() {
        validator = new TelefoneValidator();
    }

    @Test
    void shouldReturnFalseWhenValueIsNull() {
        assertFalse(validator.isValid(null, (ConstraintValidatorContext) null));
    }

    @Test
    void shouldReturnFalseWhenValueIsBlank() {
        assertFalse(validator.isValid("   ", (ConstraintValidatorContext) null));
    }

    @Test
    void shouldReturnFalseWhenValueHasNoDigits() {
        assertFalse(validator.isValid("()-", (ConstraintValidatorContext) null));
    }

    @Test
    void shouldReturnFalseWhenDigitsAreLessThanEight() {
        assertFalse(validator.isValid("1234567", (ConstraintValidatorContext) null));
    }

    @Test
    void shouldReturnTrueWhenDigitsAreExactlyEight() {
        assertTrue(validator.isValid("33334444", (ConstraintValidatorContext) null));
    }

    @Test
    void shouldReturnTrueWhenDigitsAreExactlyEleven() {
        assertTrue(validator.isValid("71999998888", (ConstraintValidatorContext) null));
    }

    @Test
    void shouldReturnFalseWhenDigitsAreMoreThanEleven() {
        assertFalse(validator.isValid("719999988887", (ConstraintValidatorContext) null));
    }

    @Test
    void shouldReturnTrueWhenFormattedValueHasValidDigitCount() {
        assertTrue(validator.isValid("(71) 99999-8888", (ConstraintValidatorContext) null));
    }
}