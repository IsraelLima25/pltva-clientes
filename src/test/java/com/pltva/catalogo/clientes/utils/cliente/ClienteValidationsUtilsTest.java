package com.pltva.catalogo.clientes.utils.cliente;

import com.pltva.catalogo.clientes.application.exception.RecursoDuplicadoException;
import com.pltva.catalogo.clientes.domain.repository.IClienteDatabaseAdapter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteValidationsUtilsTest {

    private static final String DOCUMENTO = "12345678909";
    private static final String MSG_DUPLICADO = "Já existe um cliente com o documento informado";

    @Mock
    private IClienteDatabaseAdapter clienteDatabaseAdapter;

    @InjectMocks
    private ClienteValidationsUtils clienteValidationsUtils;

    @Test
    void shouldThrowRecursoDuplicadoExceptionWhenDocumentoAlreadyExists() {
        when(clienteDatabaseAdapter.existsByDocumento(DOCUMENTO)).thenReturn(true);

        var thrown = assertThrows(
                RecursoDuplicadoException.class,
                () -> clienteValidationsUtils.validarClienteDuplicadoAoCriar(DOCUMENTO));

        assertEquals(MSG_DUPLICADO, thrown.getMessage());
        verify(clienteDatabaseAdapter).existsByDocumento(DOCUMENTO);
    }

    @Test
    void shouldNotThrowWhenDocumentoDoesNotExist() {
        when(clienteDatabaseAdapter.existsByDocumento(DOCUMENTO)).thenReturn(false);

        assertDoesNotThrow(() -> clienteValidationsUtils.validarClienteDuplicadoAoCriar(DOCUMENTO));

        verify(clienteDatabaseAdapter).existsByDocumento(DOCUMENTO);
    }
}