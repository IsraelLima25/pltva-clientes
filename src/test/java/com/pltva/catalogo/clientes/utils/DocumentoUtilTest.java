package com.pltva.catalogo.clientes.utils;

import com.pltva.catalogo.clientes.utils.validators.DocumentoUtil;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DocumentoUtilTest {

    private static final String CPF_VALIDO = "12345678909";
    private static final String CPF_FORMATADO = "123.456.789-09";
    private static final String CPF_DV_ZERO_APOS_MODULO = "10000000108";
    private static final String CNPJ_VALIDO = "11222333000181";
    private static final String CNPJ_FORMATADO = "11.222.333/0001-81";

    @Test
    void shouldReturnTrueWhenDocumentoIsNull() {
        assertTrue(DocumentoUtil.isValid(null));
    }

    @Test
    void shouldReturnTrueWhenDocumentoIsBlank() {
        assertTrue(DocumentoUtil.isValid("   "));
    }

    @Test
    void shouldReturnTrueWhenCpfIsValid() {
        assertTrue(DocumentoUtil.isValid(CPF_VALIDO));
    }

    @Test
    void shouldReturnTrueWhenCpfIsValidAndFormatted() {
        assertTrue(DocumentoUtil.isValid(CPF_FORMATADO));
    }

    @Test
    void shouldReturnTrueWhenCnpjIsValid() {
        assertTrue(DocumentoUtil.isValid(CNPJ_VALIDO));
    }

    @Test
    void shouldReturnTrueWhenCnpjIsValidAndFormatted() {
        assertTrue(DocumentoUtil.isValid(CNPJ_FORMATADO));
    }

    @Test
    void shouldReturnFalseWhenDocumentoHasNoDigits() {
        assertFalse(DocumentoUtil.isValid("abc"));
    }

    @Test
    void shouldReturnFalseWhenDocumentoLengthIsNeitherCpfNorCnpj() {
        assertFalse(DocumentoUtil.isValid("1234567890"));
    }

    @Test
    void shouldReturnFalseWhenCpfIsInvalid() {
        assertFalse(DocumentoUtil.isValid("12345678900"));
    }

    @Test
    void shouldReturnFalseWhenCnpjIsInvalid() {
        assertFalse(DocumentoUtil.isValid("11222333000180"));
    }

    @Test
    void shouldReturnTrueWhenCpfIsValidInIsValidCpf() {
        assertTrue(DocumentoUtil.isValidCpf(CPF_VALIDO));
    }

    @Test
    void shouldReturnTrueWhenCheckDigitIsZeroAfterModuloInIsValidCpf() {
        assertTrue(DocumentoUtil.isValidCpf(CPF_DV_ZERO_APOS_MODULO));
    }

    @Test
    void shouldReturnFalseWhenCpfHasAllEqualDigitsInIsValidCpf() {
        assertFalse(DocumentoUtil.isValidCpf("11111111111"));
    }

    @Test
    void shouldReturnFalseWhenCpfFirstCheckDigitIsWrongInIsValidCpf() {
        assertFalse(DocumentoUtil.isValidCpf("12345678919"));
    }

    @Test
    void shouldReturnFalseWhenCpfSecondCheckDigitIsWrongInIsValidCpf() {
        assertFalse(DocumentoUtil.isValidCpf("12345678900"));
    }

    @Test
    void shouldReturnFalseWhenCpfLengthIsNot11InIsValidCpf() {
        assertFalse(DocumentoUtil.isValidCpf("1234567890"));
    }

    @Test
    void shouldReturnTrueWhenCnpjIsValidInIsValidCnpj() {
        assertTrue(DocumentoUtil.isValidCnpj(CNPJ_VALIDO));
    }

    @Test
    void shouldReturnFalseWhenCnpjHasAllEqualDigitsInIsValidCnpj() {
        assertFalse(DocumentoUtil.isValidCnpj("11111111111111"));
    }

    @Test
    void shouldReturnFalseWhenCnpjFirstCheckDigitIsWrongInIsValidCnpj() {
        assertFalse(DocumentoUtil.isValidCnpj("11222333000191"));
    }

    @Test
    void shouldReturnFalseWhenCnpjSecondCheckDigitIsWrongInIsValidCnpj() {
        assertFalse(DocumentoUtil.isValidCnpj("11222333000180"));
    }

    @Test
    void shouldReturnFalseWhenCnpjLengthIsNot14InIsValidCnpj() {
        assertFalse(DocumentoUtil.isValidCnpj("1122233300018"));
    }
}