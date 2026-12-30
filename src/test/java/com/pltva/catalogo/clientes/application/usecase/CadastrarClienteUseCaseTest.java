package com.pltva.catalogo.clientes.application.usecase;

import com.pltva.catalogo.clientes.application.dto.CadastrarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteResponse;
import com.pltva.catalogo.clientes.application.exception.RecursoDuplicadoException;
import com.pltva.catalogo.clientes.application.mapper.ClienteMapper;
import com.pltva.catalogo.clientes.domain.entity.Cliente;
import com.pltva.catalogo.clientes.domain.entity.vo.Documento;
import com.pltva.catalogo.clientes.domain.entity.vo.Telefone;
import com.pltva.catalogo.clientes.domain.enums.StatusCliente;
import com.pltva.catalogo.clientes.domain.exception.DomainException;
import com.pltva.catalogo.clientes.domain.repository.IClienteDatabaseAdapter;
import com.pltva.catalogo.clientes.utils.cliente.ClienteValidationsUtils;
import java.time.Instant;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doThrow;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CadastrarClienteUseCaseTest {

    private static final String NOME = "Maria da Silva";
    private static final String DOCUMENTO = "12345678909";
    private static final String DOCUMENTO_INVALIDO = "12345678900";
    private static final String TELEFONE = "71999998888";
    private static final String MSG_DUPLICADO = "Já existe um cliente com o documento informado";
    private static final String MSG_NOME_VAZIO = "Nome do cliente não pode ser vazio";

    @Mock
    private IClienteDatabaseAdapter clienteDatabaseAdapter;

    @Mock
    private ClienteValidationsUtils clienteValidationsUtils;

    @Mock
    private ClienteMapper mapper;

    @InjectMocks
    private CadastrarClienteUseCase useCase;

    @Test
    void shouldReturnMappedResponseWhenDocumentoIsNotDuplicated() {
        var request = new CadastrarClienteRequest(NOME, DOCUMENTO, TELEFONE);
        var clienteSalvo = Cliente.novoCliente(NOME, new Documento(DOCUMENTO), new Telefone(TELEFONE));
        var response = new CadastrarClienteResponse(
                NOME, DOCUMENTO, TELEFONE, StatusCliente.ATIVO, Instant.now(), Instant.now());
        when(clienteDatabaseAdapter.save(any(Cliente.class))).thenReturn(clienteSalvo);
        when(mapper.toCadastrarClienteResponse(clienteSalvo)).thenReturn(response);

        var result = useCase.execute(request);

        assertSame(response, result);
        verify(clienteValidationsUtils).validarClienteDuplicadoAoCriar(DOCUMENTO);
        verify(clienteDatabaseAdapter).save(any(Cliente.class));
        verify(mapper).toCadastrarClienteResponse(clienteSalvo);
    }

    @Test
    void shouldSaveClienteWithRequestDataAndAtivoStatusWhenDocumentoIsNotDuplicated() {
        var request = new CadastrarClienteRequest(NOME, DOCUMENTO, TELEFONE);
        when(clienteDatabaseAdapter.save(any(Cliente.class))).thenAnswer(invocation -> invocation.getArgument(0));

        useCase.execute(request);

        var captor = ArgumentCaptor.forClass(Cliente.class);
        verify(clienteDatabaseAdapter).save(captor.capture());
        var clienteSalvo = captor.getValue();
        assertEquals(NOME, clienteSalvo.getNome());
        assertEquals(DOCUMENTO, clienteSalvo.getDocumento().getNumero());
        assertEquals(TELEFONE, clienteSalvo.getTelefone().getNumero());
        assertEquals(StatusCliente.ATIVO, clienteSalvo.getStatus());
    }

    @Test
    void shouldThrowRecursoDuplicadoExceptionAndNotSaveWhenDocumentoValidationFails() {
        var request = new CadastrarClienteRequest(NOME, DOCUMENTO, TELEFONE);
        doThrow(new RecursoDuplicadoException(MSG_DUPLICADO))
                .when(clienteValidationsUtils).validarClienteDuplicadoAoCriar(DOCUMENTO);

        var thrown = assertThrows(RecursoDuplicadoException.class, () -> useCase.execute(request));

        assertEquals(MSG_DUPLICADO, thrown.getMessage());
        verify(clienteDatabaseAdapter, never()).save(any(Cliente.class));
        verify(mapper, never()).toCadastrarClienteResponse(any(Cliente.class));
    }

    @Test
    void shouldThrowDomainExceptionAndNotSaveWhenDocumentoIsInvalid() {
        var request = new CadastrarClienteRequest(NOME, DOCUMENTO_INVALIDO, TELEFONE);

        var thrown = assertThrows(DomainException.class, () -> useCase.execute(request));

        assertEquals("CPF inválido", thrown.getMessage());
        verify(clienteDatabaseAdapter, never()).save(any(Cliente.class));
        verify(mapper, never()).toCadastrarClienteResponse(any(Cliente.class));
    }

    @Test
    void shouldThrowDomainExceptionAndNotSaveWhenNomeIsBlank() {
        var request = new CadastrarClienteRequest("   ", DOCUMENTO, TELEFONE);

        var thrown = assertThrows(DomainException.class, () -> useCase.execute(request));

        assertEquals(MSG_NOME_VAZIO, thrown.getMessage());
        verify(clienteDatabaseAdapter, never()).save(any(Cliente.class));
        verify(mapper, never()).toCadastrarClienteResponse(any(Cliente.class));
    }
}