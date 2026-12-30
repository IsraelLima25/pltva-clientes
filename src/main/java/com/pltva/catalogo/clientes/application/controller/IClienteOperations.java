package com.pltva.catalogo.clientes.application.controller;

import com.pltva.catalogo.clientes.application.dto.BuscarClienteResponse;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteResponse;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

public sealed interface IClienteOperations permits ClienteController {

    @PostMapping
    CadastrarClienteResponse cadastrarCliente(@Valid @RequestBody CadastrarClienteRequest request);

    @GetMapping("/{documento}")
    BuscarClienteResponse buscarClientePorDocumento(@PathVariable(name = "documento") String documento);
}
