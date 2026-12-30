package com.pltva.catalogo.clientes.application.controller;

import com.pltva.catalogo.clientes.application.dto.*;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

public sealed interface IClienteOperations permits ClienteController {

    @PostMapping
    CadastrarClienteResponse cadastrarCliente(@Valid @RequestBody CadastrarClienteRequest request);

    @GetMapping("/{documento}")
    BuscarClienteResponse buscarClientePorDocumento(@PathVariable(name = "documento") String documento);

    @PutMapping("/{documento}")
    AtualizarClienteResponse atualizarCliente(@PathVariable(name = "documento") String documento,
                                              @Valid @RequestBody AtualizarClienteRequest request);
}
