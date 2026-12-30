package com.pltva.catalogo.clientes.utils;

import com.pltva.catalogo.clientes.utils.validators.DocumentoValidator;
import jakarta.validation.ConstraintValidatorContext;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

@ExtendWith(MockitoExtension.class)
class DocumentoValidatorTest {

    private static final String CPF_VALIDO = "12345678909";
    private static final String CPF_FORMATADO = "123.456.789-09";
    private static final String CNPJ_VALIDO = "11222333000181";
    private static final String CNPJ_FORMATADO = "11.222.333/0001-81";
    private static final String CPF_INVALIDO = "12345678900";
    private static final String CNPJ_INVALIDO = "11222333000180";

    @Mock
    private ConstraintValidatorContext context;

    private DocumentoValidator validator;

    @BeforeEach
    void setUp() {
        validator = new DocumentoValidator();
    }

    @Test
    void shouldReturnTrueWhenValueIsNull() {
        assertTrue(validator.isValid(null, context));
    }

    @Test
    void shouldReturnTrueWhenCpfIsValid() {
        assertTrue(validator.isValid(CPF_VALIDO, context));
    }

    @Test
    void shouldReturnTrueWhenCpfIsValidAndFormatted() {
        assertTrue(validator.isValid(CPF_FORMATADO, context));
    }

    @Test
    void shouldReturnTrueWhenCnpjIsValid() {
        assertTrue(validator.isValid(CNPJ_VALIDO, context));
    }

    @Test
    void shouldReturnTrueWhenCnpjIsValidAndFormatted() {
        assertTrue(validator.isValid(CNPJ_FORMATADO, context));
    }

    @Test
    void shouldReturnFalseWhenCpfCheckDigitsAreInvalid() {
        assertFalse(validator.isValid(CPF_INVALIDO, context));
    }

    @Test
    void shouldReturnFalseWhenCnpjCheckDigitsAreInvalid() {
        assertFalse(validator.isValid(CNPJ_INVALIDO, context));
    }

    @Test
    void shouldReturnFalseWhenValueIsBlank() {
        assertFalse(validator.isValid("", context));
    }

    @Test
    void shouldReturnFalseWhenValueIsNotCpfNorCnpj() {
        assertFalse(validator.isValid("abc", context));
    }
}