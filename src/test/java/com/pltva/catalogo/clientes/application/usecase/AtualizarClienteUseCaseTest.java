package com.pltva.catalogo.clientes.application.usecase;

import com.pltva.catalogo.clientes.application.dto.AtualizarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.AtualizarClienteResponse;
import com.pltva.catalogo.clientes.application.exception.ConflitoException;
import com.pltva.catalogo.clientes.application.exception.DocumentException;
import com.pltva.catalogo.clientes.application.exception.RecursoDuplicadoException;
import com.pltva.catalogo.clientes.application.exception.RecursoNaoEncontradoException;
import com.pltva.catalogo.clientes.application.mapper.ClienteMapper;
import com.pltva.catalogo.clientes.domain.entity.Cliente;
import com.pltva.catalogo.clientes.domain.entity.vo.Documento;
import com.pltva.catalogo.clientes.domain.entity.vo.Telefone;
import com.pltva.catalogo.clientes.domain.enums.StatusCliente;
import com.pltva.catalogo.clientes.domain.exception.DomainException;
import com.pltva.catalogo.clientes.domain.repository.IClienteDatabaseAdapter;
import java.time.Instant;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.OptimisticLockingFailureException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AtualizarClienteUseCaseTest {

    private static final String ID = "65a1f0c2e4b0a1b2c3d4e5f6";
    private static final String NOME = "Maria da Silva";
    private static final String DOCUMENTO = "12345678909";
    private static final String TELEFONE = "71999998888";
    private static final String NOME_NOVO = "Maria Souza";
    private static final String DOCUMENTO_NOVO = "11144477735";
    private static final String TELEFONE_NOVO = "71988887777";
    private static final String DOCUMENTO_INVALIDO = "12345678900";
    private static final String TELEFONE_INVALIDO = "123";
    private static final String MSG_NAO_ENCONTRADO = "Cliente não encontrado";
    private static final String MSG_DOCUMENTO_INVALIDO = "Documento inválido";
    private static final String MSG_NOME_VAZIO = "Nome do cliente não pode ser vazio";
    private static final String MSG_CONFLITO = "O cliente foi alterado por outra requisição. Consulte e tente novamente";
    private static final String MSG_DUPLICADO = "Já existe um cliente com o documento informado";

    @Mock
    private IClienteDatabaseAdapter clienteDatabaseAdapter;

    @Mock
    private ClienteMapper mapper;

    @InjectMocks
    private AtualizarClienteUseCase useCase;

    @Test
    void shouldUpdateClienteAndReturnMappedResponseWhenClienteExists() {
        var cliente = clienteComVersao(3L);
        var request = new AtualizarClienteRequest(NOME_NOVO, DOCUMENTO_NOVO, TELEFONE_NOVO, StatusCliente.ATIVO);
        var response = new AtualizarClienteResponse(
                NOME_NOVO,
                DOCUMENTO_NOVO,
                TELEFONE_NOVO,
                StatusCliente.ATIVO,
                Instant.now(),
                Instant.now());
        when(clienteDatabaseAdapter.findByDocumento(DOCUMENTO)).thenReturn(Optional.of(cliente));
        when(clienteDatabaseAdapter.save(cliente)).thenReturn(cliente);
        when(mapper.toAtualizarClienteResponse(cliente)).thenReturn(response);

        var result = useCase.execute(DOCUMENTO, request);

        assertSame(response, result);
        assertEquals(NOME_NOVO, cliente.getNome());
        assertEquals(DOCUMENTO_NOVO, cliente.getDocumento().getNumero());
        assertEquals(TELEFONE_NOVO, cliente.getTelefone().getNumero());
        verify(clienteDatabaseAdapter).findByDocumento(DOCUMENTO);
        verify(clienteDatabaseAdapter).save(cliente);
        verify(mapper).toAtualizarClienteResponse(cliente);
    }

    @Test
    void shouldKeepVersaoLoadedFromDatabaseWhenClienteIsSaved() {
        var cliente = clienteComVersao(3L);
        var request = new AtualizarClienteRequest(NOME_NOVO, DOCUMENTO_NOVO, TELEFONE_NOVO, StatusCliente.ATIVO);
        when(clienteDatabaseAdapter.findByDocumento(DOCUMENTO)).thenReturn(Optional.of(cliente));
        when(clienteDatabaseAdapter.save(cliente)).thenReturn(cliente);

        useCase.execute(DOCUMENTO, request);

        assertEquals(3L, cliente.getVersao());
    }

    @Test
    void shouldThrowRecursoNaoEncontradoExceptionAndNotSaveWhenClienteDoesNotExist() {
        var request = new AtualizarClienteRequest(NOME_NOVO, DOCUMENTO_NOVO, TELEFONE_NOVO, StatusCliente.ATIVO);
        when(clienteDatabaseAdapter.findByDocumento(DOCUMENTO)).thenReturn(Optional.empty());

        var thrown = assertThrows(
                RecursoNaoEncontradoException.class, () -> useCase.execute(DOCUMENTO, request));

        assertEquals(MSG_NAO_ENCONTRADO, thrown.getMessage());
        verify(clienteDatabaseAdapter, never()).save(any(Cliente.class));
        verifyNoInteractions(mapper);
    }

    @Test
    void shouldThrowDocumentExceptionWithoutQueryingWhenPathDocumentoIsInvalid() {
        var request = new AtualizarClienteRequest(NOME_NOVO, DOCUMENTO_NOVO, TELEFONE_NOVO, StatusCliente.ATIVO);

        var thrown = assertThrows(
                DocumentException.class, () -> useCase.execute(DOCUMENTO_INVALIDO, request));

        assertEquals(MSG_DOCUMENTO_INVALIDO, thrown.getMessage());
        verify(clienteDatabaseAdapter, never()).findByDocumento(anyString());
        verify(clienteDatabaseAdapter, never()).save(any(Cliente.class));
        verifyNoInteractions(mapper);
    }

    @Test
    void shouldThrowDomainExceptionAndNotSaveWhenRequestDocumentoIsInvalid() {
        var cliente = clienteComVersao(0L);
        var request = new AtualizarClienteRequest(NOME_NOVO, DOCUMENTO_INVALIDO, TELEFONE_NOVO, StatusCliente.ATIVO);
        when(clienteDatabaseAdapter.findByDocumento(DOCUMENTO)).thenReturn(Optional.of(cliente));

        var thrown = assertThrows(DomainException.class, () -> useCase.execute(DOCUMENTO, request));

        assertEquals("CPF inválido", thrown.getMessage());
        assertEquals(NOME, cliente.getNome());
        verify(clienteDatabaseAdapter, never()).save(any(Cliente.class));
        verifyNoInteractions(mapper);
    }

    @Test
    void shouldThrowDomainExceptionAndNotSaveWhenRequestTelefoneIsInvalid() {
        var cliente = clienteComVersao(0L);
        var request = new AtualizarClienteRequest(NOME_NOVO, DOCUMENTO_NOVO, TELEFONE_INVALIDO, StatusCliente.ATIVO);
        when(clienteDatabaseAdapter.findByDocumento(DOCUMENTO)).thenReturn(Optional.of(cliente));

        var thrown = assertThrows(DomainException.class, () -> useCase.execute(DOCUMENTO, request));

        assertEquals("Telefone deve ter entre 8 e 11 dígitos", thrown.getMessage());
        verify(clienteDatabaseAdapter, never()).save(any(Cliente.class));
        verifyNoInteractions(mapper);
    }

    @Test
    void shouldThrowDomainExceptionAndKeepStateWhenRequestNomeIsBlank() {
        var cliente = clienteComVersao(0L);
        var request = new AtualizarClienteRequest("   ", DOCUMENTO_NOVO, TELEFONE_NOVO, StatusCliente.ATIVO);
        when(clienteDatabaseAdapter.findByDocumento(DOCUMENTO)).thenReturn(Optional.of(cliente));

        var thrown = assertThrows(DomainException.class, () -> useCase.execute(DOCUMENTO, request));

        assertEquals(MSG_NOME_VAZIO, thrown.getMessage());
        assertEquals(NOME, cliente.getNome());
        assertEquals(DOCUMENTO, cliente.getDocumento().getNumero());
        verify(clienteDatabaseAdapter, never()).save(any(Cliente.class));
        verifyNoInteractions(mapper);
    }

    @Test
    void shouldThrowConflitoExceptionAndNotMapWhenSaveFailsWithOptimisticLock() {
        var cliente = clienteComVersao(0L);
        var request = new AtualizarClienteRequest(NOME_NOVO, DOCUMENTO_NOVO, TELEFONE_NOVO, StatusCliente.ATIVO);
        when(clienteDatabaseAdapter.findByDocumento(DOCUMENTO)).thenReturn(Optional.of(cliente));
        when(clienteDatabaseAdapter.save(cliente))
                .thenThrow(new OptimisticLockingFailureException("versão desatualizada"));

        var thrown = assertThrows(ConflitoException.class, () -> useCase.execute(DOCUMENTO, request));

        assertEquals(MSG_CONFLITO, thrown.getMessage());
        verifyNoInteractions(mapper);
    }

    @Test
    void shouldThrowRecursoDuplicadoExceptionAndNotMapWhenSaveFailsWithDuplicateKey() {
        var cliente = clienteComVersao(0L);
        var request = new AtualizarClienteRequest(NOME_NOVO, DOCUMENTO_NOVO, TELEFONE_NOVO, StatusCliente.ATIVO);
        when(clienteDatabaseAdapter.findByDocumento(DOCUMENTO)).thenReturn(Optional.of(cliente));
        when(clienteDatabaseAdapter.save(cliente))
                .thenThrow(new DuplicateKeyException("chave duplicada"));

        var thrown = assertThrows(RecursoDuplicadoException.class, () -> useCase.execute(DOCUMENTO, request));

        assertEquals(MSG_DUPLICADO, thrown.getMessage());
        verifyNoInteractions(mapper);
    }

    private Cliente clienteComVersao(Long versao) {
        return Cliente.clienteExistente(
                ID,
                NOME,
                new Documento(DOCUMENTO),
                new Telefone(TELEFONE),
                StatusCliente.ATIVO,
                Instant.now(),
                Instant.now(),
                versao);
    }
}