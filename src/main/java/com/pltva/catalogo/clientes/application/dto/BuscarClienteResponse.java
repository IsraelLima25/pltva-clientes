package com.pltva.catalogo.clientes.application.dto;

import com.pltva.catalogo.clientes.domain.enums.StatusCliente;

public record BuscarClienteResponse(
        String nome,
        String documento,
        String telefone,
        StatusCliente statusCliente
) { }
