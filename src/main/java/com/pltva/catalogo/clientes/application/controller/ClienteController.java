package com.pltva.catalogo.clientes.application.controller;

import com.pltva.catalogo.clientes.application.dto.*;
import com.pltva.catalogo.clientes.domain.usecase.IAtualizarClienteUseCase;
import com.pltva.catalogo.clientes.domain.usecase.IBuscarClientePorDocumentoUseCase;
import com.pltva.catalogo.clientes.domain.usecase.ICadastrarClienteUseCase;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/clientes")
@AllArgsConstructor
public final class ClienteController implements IClienteOperations {

    private final ICadastrarClienteUseCase cadastrarClienteUseCase;
    private final IBuscarClientePorDocumentoUseCase buscarClientePorDocumentoUseCase;
    private final IAtualizarClienteUseCase atualizarClienteUseCase;

    @Override
    public CadastrarClienteResponse cadastrarCliente(CadastrarClienteRequest request) {
        return cadastrarClienteUseCase.execute(request);
    }

    @Override
    public BuscarClienteResponse buscarClientePorDocumento(String documento) {
        return buscarClientePorDocumentoUseCase.execute(documento);
    }

    @Override
    public AtualizarClienteResponse atualizarCliente(String documento, AtualizarClienteRequest request) {
        return atualizarClienteUseCase.execute(documento, request);
    }
}
