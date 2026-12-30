package com.pltva.catalogo.clientes.application.dto;

import com.pltva.catalogo.clientes.domain.enums.StatusCliente;
import com.pltva.catalogo.clientes.utils.validators.Documento;
import com.pltva.catalogo.clientes.utils.validators.Telefone;
import jakarta.validation.constraints.NotBlank;

public record AtualizarClienteRequest(
        @NotBlank
        String nome,
        @Documento
        String documento,
        @Telefone
        String telefone,
        StatusCliente statusCliente
) { }
