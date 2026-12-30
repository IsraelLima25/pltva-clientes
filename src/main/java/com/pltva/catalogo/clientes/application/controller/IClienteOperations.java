package com.pltva.catalogo.clientes.application.controller;

import com.pltva.catalogo.clientes.application.dto.CadastrarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public sealed interface IClienteOperations permits ClienteController {

    @PostMapping
    CadastrarClienteResponse cadastrarCliente(@Valid @RequestBody CadastrarClienteRequest request);
}
