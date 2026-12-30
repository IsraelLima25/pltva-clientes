package com.pltva.catalogo.clientes.domain.entity.vo;

import com.pltva.catalogo.clientes.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class DocumentoTest {

    private static final String CPF_VALIDO = "12345678909";
    private static final String CNPJ_VALIDO = "11222333000181";
    private static final String MSG_VAZIO = "Documento não pode ser vazio";
    private static final String MSG_TAMANHO = "Documento deve ser CPF (11 dígitos) ou CNPJ (14 dígitos)";

    @Test
    void shouldStoreOnlyDigitsWhenCpfIsFormatted() {
        var documento = new Documento("123.456.789-09");

        assertEquals(CPF_VALIDO, documento.getNumero());
    }

    @Test
    void shouldStoreOnlyDigitsWhenCnpjIsFormatted() {
        var documento = new Documento("11.222.333/0001-81");

        assertEquals(CNPJ_VALIDO, documento.getNumero());
    }

    @Test
    void shouldAcceptCpfWhenFirstCheckDigitComputesToTen() {
        var documento = new Documento("10000000108");

        assertEquals("10000000108", documento.getNumero());
    }

    @Test
    void shouldThrowDomainExceptionWhenNumeroIsNull() {
        var thrown = assertThrows(DomainException.class, () -> new Documento(null));

        assertEquals(MSG_VAZIO, thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenNumeroIsBlank() {
        var thrown = assertThrows(DomainException.class, () -> new Documento("   "));

        assertEquals(MSG_VAZIO, thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenNumeroHasNoDigits() {
        var thrown = assertThrows(DomainException.class, () -> new Documento("abc"));

        assertEquals(MSG_TAMANHO, thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenDigitsLengthIsNeitherCpfNorCnpj() {
        var thrown = assertThrows(DomainException.class, () -> new Documento("1234567890"));

        assertEquals(MSG_TAMANHO, thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenCpfHasAllEqualDigits() {
        var thrown = assertThrows(DomainException.class, () -> new Documento("11111111111"));

        assertEquals("CPF inválido", thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenCpfCheckDigitsAreInvalid() {
        var thrown = assertThrows(DomainException.class, () -> new Documento("12345678900"));

        assertEquals("CPF inválido", thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenCnpjHasAllEqualDigits() {
        var thrown = assertThrows(DomainException.class, () -> new Documento("11111111111111"));

        assertEquals("CNPJ inválido", thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenCnpjCheckDigitsAreInvalid() {
        var thrown = assertThrows(DomainException.class, () -> new Documento("11222333000180"));

        assertEquals("CNPJ inválido", thrown.getMessage());
    }

    @Test
    void shouldBeEqualAndHaveSameHashCodeWhenNumeroIsSameAfterFormatting() {
        var formatado = new Documento("123.456.789-09");
        var apenasDigitos = new Documento(CPF_VALIDO);

        assertEquals(formatado, apenasDigitos);
        assertEquals(formatado.hashCode(), apenasDigitos.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenNumeroIsDifferent() {
        var cpf = new Documento(CPF_VALIDO);
        var outro = new Documento("10000000108");

        assertNotEquals(cpf, outro);
    }

    @Test
    void shouldBeEqualToItselfWhenComparedWithSameInstance() {
        var documento = new Documento(CPF_VALIDO);

        assertEquals(documento, documento);
    }

    @Test
    void shouldNotBeEqualWhenComparedWithNull() {
        var documento = new Documento(CPF_VALIDO);

        assertNotEquals(documento, null);
    }

    @Test
    void shouldNotBeEqualWhenComparedWithDifferentType() {
        var documento = new Documento(CPF_VALIDO);

        assertTrue(!documento.equals(CPF_VALIDO));
    }
}