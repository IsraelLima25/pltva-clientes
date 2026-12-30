package com.pltva.catalogo.clientes.application.controller;

import com.pltva.catalogo.clientes.application.dto.BuscarClienteResponse;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteResponse;
import com.pltva.catalogo.clientes.domain.usecase.IBuscarClientePorDocumentoUseCase;
import com.pltva.catalogo.clientes.domain.usecase.ICadastrarClienteUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoMoreInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ClienteControllerTest {

    private static final String DOCUMENTO = "12345678909";

    @Mock
    private ICadastrarClienteUseCase cadastrarClienteUseCase;

    @Mock
    private CadastrarClienteRequest request;

    @Mock
    private CadastrarClienteResponse cadastrarClienteResponse;

    @Mock
    private IBuscarClientePorDocumentoUseCase buscarClientePorDocumentoUseCase;

    @Mock
    private BuscarClienteResponse buscarClienteResponse;

    @InjectMocks
    private ClienteController controller;

    @Test
    void shouldReturnUseCaseResponseWhenCadastrarClienteIsCalled() {
        when(cadastrarClienteUseCase.execute(request)).thenReturn(cadastrarClienteResponse);

        CadastrarClienteResponse result = controller.cadastrarCliente(request);

        assertSame(cadastrarClienteResponse, result);
        verify(cadastrarClienteUseCase).execute(request);
        verifyNoMoreInteractions(cadastrarClienteUseCase);
    }

    @Test
    void shouldPropagateExceptionWhenUseCaseThrows() {
        RuntimeException expected = new RuntimeException("erro ao cadastrar");
        when(cadastrarClienteUseCase.execute(request)).thenThrow(expected);

        RuntimeException thrown = assertThrows(
                RuntimeException.class,
                () -> controller.cadastrarCliente(request)
        );

        assertSame(expected, thrown);
        verify(cadastrarClienteUseCase).execute(request);
    }

    @Test
    void shouldReturnUseCaseResponseWhenBuscarClientePorDocumentoIsCalled() {
        when(buscarClientePorDocumentoUseCase.execute(DOCUMENTO)).thenReturn(buscarClienteResponse);

        var result = controller.buscarClientePorDocumento(DOCUMENTO);

        assertSame(buscarClienteResponse, result);
        verify(buscarClientePorDocumentoUseCase).execute(DOCUMENTO);
        verifyNoMoreInteractions(buscarClientePorDocumentoUseCase);
    }

}