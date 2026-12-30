package com.pltva.catalogo.clientes.infra;

import com.pltva.catalogo.clientes.application.mapper.ClienteMapper;
import com.pltva.catalogo.clientes.domain.entity.Cliente;
import com.pltva.catalogo.clientes.infra.database.documents.ClienteDocument;
import com.pltva.catalogo.clientes.infra.database.documents.IClienteRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteDatabaseAdapterTest {

    private static final String DOCUMENTO = "12345678909";

    @Mock
    private ClienteMapper mapper;

    @Mock
    private IClienteRepository repository;

    @InjectMocks
    private ClienteDatabaseAdapter adapter;

    @Test
    void shouldReturnMappedClienteWhenSaveIsCalled() {
        var cliente = mock(Cliente.class);
        var documentParaSalvar = mock(ClienteDocument.class);
        var documentSalvo = mock(ClienteDocument.class);
        var clienteDominio = mock(Cliente.class);
        when(mapper.toClienteDocument(cliente)).thenReturn(documentParaSalvar);
        when(repository.save(documentParaSalvar)).thenReturn(documentSalvo);
        when(mapper.toClienteDomain(documentSalvo)).thenReturn(clienteDominio);

        var result = adapter.save(cliente);

        assertSame(clienteDominio, result);
        verify(mapper).toClienteDocument(cliente);
        verify(repository).save(documentParaSalvar);
        verify(mapper).toClienteDomain(documentSalvo);
    }

    @Test
    void shouldReturnTrueWhenDocumentoExists() {
        when(repository.existsByDocumento(DOCUMENTO)).thenReturn(true);

        var result = adapter.existsByDocumento(DOCUMENTO);

        assertTrue(result);
        verify(repository).existsByDocumento(DOCUMENTO);
    }

    @Test
    void shouldReturnFalseWhenDocumentoDoesNotExist() {
        when(repository.existsByDocumento(DOCUMENTO)).thenReturn(false);

        var result = adapter.existsByDocumento(DOCUMENTO);

        assertFalse(result);
        verify(repository).existsByDocumento(DOCUMENTO);
    }
}