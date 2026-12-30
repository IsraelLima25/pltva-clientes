package com.pltva.catalogo.clientes.application.dto;

import com.pltva.catalogo.clientes.domain.enums.StatusCliente;

import java.time.Instant;

public record AtualizarClienteResponse(
        String nome,
        String documento,
        String telefone,
        StatusCliente statusCliente,
        Instant dataCriacao,
        Instant dataAtualizacao
){ }
