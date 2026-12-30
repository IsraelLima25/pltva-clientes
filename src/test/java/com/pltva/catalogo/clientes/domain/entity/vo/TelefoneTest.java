package com.pltva.catalogo.clientes.domain.entity.vo;

import com.pltva.catalogo.clientes.domain.exception.DomainException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class TelefoneTest {

    private static final String MSG_VAZIO = "Telefone não pode ser vazio";
    private static final String MSG_TAMANHO = "Telefone deve ter entre 8 e 11 dígitos";

    @Test
    void shouldStoreOnlyDigitsWhenTelefoneIsFormatted() {
        var telefone = new Telefone("(71) 99999-8888");

        assertEquals("71999998888", telefone.getNumero());
    }

    @Test
    void shouldAcceptTelefoneWithEightDigits() {
        var telefone = new Telefone("33334444");

        assertEquals("33334444", telefone.getNumero());
    }

    @Test
    void shouldAcceptTelefoneWithElevenDigits() {
        var telefone = new Telefone("71999998888");

        assertEquals("71999998888", telefone.getNumero());
    }

    @Test
    void shouldThrowDomainExceptionWhenNumeroIsNull() {
        var thrown = assertThrows(DomainException.class, () -> new Telefone(null));

        assertEquals(MSG_VAZIO, thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenNumeroIsBlank() {
        var thrown = assertThrows(DomainException.class, () -> new Telefone("   "));

        assertEquals(MSG_VAZIO, thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenNumeroHasNoDigits() {
        var thrown = assertThrows(DomainException.class, () -> new Telefone("()-"));

        assertEquals(MSG_TAMANHO, thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenDigitsAreLessThanEight() {
        var thrown = assertThrows(DomainException.class, () -> new Telefone("1234567"));

        assertEquals(MSG_TAMANHO, thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenDigitsAreMoreThanEleven() {
        var thrown = assertThrows(DomainException.class, () -> new Telefone("719999988887"));

        assertEquals(MSG_TAMANHO, thrown.getMessage());
    }

    @Test
    void shouldBeEqualAndHaveSameHashCodeWhenNumeroIsSameAfterFormatting() {
        var formatado = new Telefone("(71) 99999-8888");
        var apenasDigitos = new Telefone("71999998888");

        assertEquals(formatado, apenasDigitos);
        assertEquals(formatado.hashCode(), apenasDigitos.hashCode());
    }

    @Test
    void shouldNotBeEqualWhenNumeroIsDifferent() {
        var telefone = new Telefone("71999998888");
        var outro = new Telefone("71988887777");

        assertNotEquals(telefone, outro);
    }

    @Test
    void shouldBeEqualToItselfWhenComparedWithSameInstance() {
        var telefone = new Telefone("71999998888");

        assertEquals(telefone, telefone);
    }

    @Test
    void shouldNotBeEqualWhenComparedWithNull() {
        var telefone = new Telefone("71999998888");

        assertNotEquals(telefone, null);
    }

    @Test
    void shouldNotBeEqualWhenComparedWithDifferentType() {
        var telefone = new Telefone("71999998888");

        assertNotEquals(telefone, "71999998888");
    }
}