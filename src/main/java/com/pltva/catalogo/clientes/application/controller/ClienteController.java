package com.pltva.catalogo.clientes.application.controller;

import com.pltva.catalogo.clientes.application.dto.CadastrarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteResponse;
import com.pltva.catalogo.clientes.domain.usecase.ICadastrarClienteUseCase;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/clientes")
@AllArgsConstructor
public final class ClienteController implements IClienteOperations {

    private final ICadastrarClienteUseCase cadastrarClienteUseCase;

    @Override
    public CadastrarClienteResponse cadastrarCliente(CadastrarClienteRequest request) {
        return cadastrarClienteUseCase.execute(request);
    }
}
