package com.pltva.catalogo.clientes.application.controller;

import com.pltva.catalogo.clientes.application.dto.CadastrarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteResponse;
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

    @Mock
    private ICadastrarClienteUseCase cadastrarClienteUseCase;

    @Mock
    private CadastrarClienteRequest request;

    @Mock
    private CadastrarClienteResponse response;

    @InjectMocks
    private ClienteController controller;

    @Test
    void shouldReturnUseCaseResponseWhenCadastrarClienteIsCalled() {
        when(cadastrarClienteUseCase.execute(request)).thenReturn(response);

        CadastrarClienteResponse result = controller.cadastrarCliente(request);

        assertSame(response, result);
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

}