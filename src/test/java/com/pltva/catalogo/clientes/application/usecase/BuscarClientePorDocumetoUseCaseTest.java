package com.pltva.catalogo.clientes.application.usecase;

import com.pltva.catalogo.clientes.application.dto.BuscarClienteResponse;
import com.pltva.catalogo.clientes.application.exception.DocumentException;
import com.pltva.catalogo.clientes.application.exception.RecursoNaoEncontradoException;
import com.pltva.catalogo.clientes.application.mapper.ClienteMapper;
import com.pltva.catalogo.clientes.domain.entity.Cliente;
import com.pltva.catalogo.clientes.domain.entity.vo.Documento;
import com.pltva.catalogo.clientes.domain.entity.vo.Telefone;
import com.pltva.catalogo.clientes.domain.repository.IClienteDatabaseAdapter;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class BuscarClientePorDocumetoUseCaseTest {

    private static final String NOME = "Maria da Silva";
    private static final String DOCUMENTO = "12345678909";
    private static final String DOCUMENTO_INVALIDO = "12345678900";
    private static final String TELEFONE = "71999998888";
    private static final String MSG_NAO_ENCONTRADO = "Cliente não encontrado";
    private static final String MSG_DOCUMENTO_INVALIDO = "Documento inválido para busca";

    @Mock
    private IClienteDatabaseAdapter clienteDatabaseAdapter;

    @Mock
    private ClienteMapper mapper;

    @Mock
    private BuscarClienteResponse response;

    @InjectMocks
    private BuscarClientePorDocumetoUseCase useCase;

    @Test
    void shouldReturnMappedResponseWhenDocumentoIsValidAndClienteExists() {
        var cliente = Cliente.novoCliente(NOME, new Documento(DOCUMENTO), new Telefone(TELEFONE));
        when(clienteDatabaseAdapter.findByDocumento(DOCUMENTO)).thenReturn(Optional.of(cliente));
        when(mapper.toBuscarClienteResponse(cliente)).thenReturn(response);

        var result = useCase.execute(DOCUMENTO);

        assertSame(response, result);
        verify(clienteDatabaseAdapter).findByDocumento(DOCUMENTO);
        verify(mapper).toBuscarClienteResponse(cliente);
    }

    @Test
    void shouldThrowRecursoNaoEncontradoExceptionWhenClienteDoesNotExist() {
        when(clienteDatabaseAdapter.findByDocumento(DOCUMENTO)).thenReturn(Optional.empty());

        var thrown = assertThrows(RecursoNaoEncontradoException.class, () -> useCase.execute(DOCUMENTO));

        assertEquals(MSG_NAO_ENCONTRADO, thrown.getMessage());
        verify(mapper, never()).toBuscarClienteResponse(any(Cliente.class));
    }

    @Test
    void shouldThrowDocumentExceptionWithoutQueryingWhenDocumentoIsInvalid() {
        var thrown = assertThrows(DocumentException.class, () -> useCase.execute(DOCUMENTO_INVALIDO));

        assertEquals(MSG_DOCUMENTO_INVALIDO, thrown.getMessage());
        verify(clienteDatabaseAdapter, never()).findByDocumento(anyString());
        verifyNoInteractions(mapper);
    }
}