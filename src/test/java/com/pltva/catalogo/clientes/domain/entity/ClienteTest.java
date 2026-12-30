package com.pltva.catalogo.clientes.domain.entity;

import com.pltva.catalogo.clientes.domain.entity.vo.Documento;
import com.pltva.catalogo.clientes.domain.entity.vo.Telefone;
import com.pltva.catalogo.clientes.domain.enums.StatusCliente;
import com.pltva.catalogo.clientes.domain.exception.DomainException;
import java.time.Instant;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ClienteTest {

    private static final String NOME = "Maria da Silva";
    private static final String NOME_ATUALIZADO = "Maria Souza";
    private static final String DOCUMENTO = "12345678909";
    private static final String DOCUMENTO_ATUALIZADO = "11144477735";
    private static final String TELEFONE = "71999998888";
    private static final String TELEFONE_ATUALIZADO = "71988887777";
    private static final String ID = "65a1f0c2e4b0a1b2c3d4e5f6";
    private static final String MSG_NOME_VAZIO = "Nome do cliente não pode ser vazio";

    @Test
    void shouldCreateClienteWithAtivoStatusAndNullIdWhenNovoClienteIsCalled() {
        var cliente = Cliente.novoCliente(NOME, new Documento(DOCUMENTO), new Telefone(TELEFONE));

        assertNull(cliente.getId());
        assertEquals(NOME, cliente.getNome());
        assertEquals(DOCUMENTO, cliente.getDocumento().getNumero());
        assertEquals(TELEFONE, cliente.getTelefone().getNumero());
        assertEquals(StatusCliente.ATIVO, cliente.getStatus());
        assertNotNull(cliente.getDataCriacao());
        assertNotNull(cliente.getDataAtualizacao());
    }

    @Test
    void shouldThrowDomainExceptionWhenNovoClienteHasNullNome() {
        var documento = new Documento(DOCUMENTO);
        var telefone = new Telefone(TELEFONE);

        var thrown = assertThrows(
                DomainException.class, () -> Cliente.novoCliente(null, documento, telefone));

        assertEquals(MSG_NOME_VAZIO, thrown.getMessage());
    }

    @Test
    void shouldThrowDomainExceptionWhenNovoClienteHasBlankNome() {
        var documento = new Documento(DOCUMENTO);
        var telefone = new Telefone(TELEFONE);

        var thrown = assertThrows(
                DomainException.class, () -> Cliente.novoCliente("   ", documento, telefone));

        assertEquals(MSG_NOME_VAZIO, thrown.getMessage());
    }

    @Test
    void shouldKeepAllFieldsWhenClienteExistenteIsCalled() {
        var criacao = Instant.parse("2026-01-01T10:00:00Z");
        var atualizacao = Instant.parse("2026-01-02T10:00:00Z");

        var cliente = Cliente.clienteExistente(
                ID,
                NOME,
                new Documento(DOCUMENTO),
                new Telefone(TELEFONE),
                StatusCliente.INATIVO,
                criacao,
                atualizacao);

        assertEquals(ID, cliente.getId());
        assertEquals(NOME, cliente.getNome());
        assertEquals(DOCUMENTO, cliente.getDocumento().getNumero());
        assertEquals(TELEFONE, cliente.getTelefone().getNumero());
        assertEquals(StatusCliente.INATIVO, cliente.getStatus());
        assertEquals(criacao, cliente.getDataCriacao());
        assertEquals(atualizacao, cliente.getDataAtualizacao());
    }

    @Test
    void shouldThrowDomainExceptionWhenClienteExistenteHasBlankNome() {
        var documento = new Documento(DOCUMENTO);
        var telefone = new Telefone(TELEFONE);
        var agora = Instant.now();

        var thrown = assertThrows(
                DomainException.class,
                () -> Cliente.clienteExistente(ID, "", documento, telefone, StatusCliente.ATIVO, agora, agora));

        assertEquals(MSG_NOME_VAZIO, thrown.getMessage());
    }

    @Test
    void shouldUpdateNomeDocumentoAndTelefoneWhenAtualizarIsCalled() {
        var cliente = Cliente.novoCliente(NOME, new Documento(DOCUMENTO), new Telefone(TELEFONE));

        cliente.atualizar(NOME_ATUALIZADO, new Documento(DOCUMENTO_ATUALIZADO), new Telefone(TELEFONE_ATUALIZADO));

        assertEquals(NOME_ATUALIZADO, cliente.getNome());
        assertEquals(DOCUMENTO_ATUALIZADO, cliente.getDocumento().getNumero());
        assertEquals(TELEFONE_ATUALIZADO, cliente.getTelefone().getNumero());
    }

    @Test
    void shouldThrowDomainExceptionAndKeepStateWhenAtualizarHasBlankNome() {
        var cliente = Cliente.novoCliente(NOME, new Documento(DOCUMENTO), new Telefone(TELEFONE));
        var documentoAntes = cliente.getDocumento();
        var telefoneAntes = cliente.getTelefone();

        var thrown = assertThrows(
                DomainException.class,
                () -> cliente.atualizar(" ", new Documento(DOCUMENTO_ATUALIZADO), new Telefone(TELEFONE_ATUALIZADO)));

        assertEquals(MSG_NOME_VAZIO, thrown.getMessage());
        assertEquals(NOME, cliente.getNome());
        assertEquals(documentoAntes, cliente.getDocumento());
        assertEquals(telefoneAntes, cliente.getTelefone());
    }

    @Test
    void shouldSetStatusToInativoWhenDesativarIsCalled() {
        var cliente = Cliente.novoCliente(NOME, new Documento(DOCUMENTO), new Telefone(TELEFONE));

        cliente.desativar();

        assertEquals(StatusCliente.INATIVO, cliente.getStatus());
    }

    @Test
    void shouldSetStatusToAtivoWhenAtivarIsCalled() {
        var cliente = Cliente.clienteExistente(
                ID,
                NOME,
                new Documento(DOCUMENTO),
                new Telefone(TELEFONE),
                StatusCliente.INATIVO,
                Instant.now(),
                Instant.now());

        cliente.ativar();

        assertEquals(StatusCliente.ATIVO, cliente.getStatus());
    }
}