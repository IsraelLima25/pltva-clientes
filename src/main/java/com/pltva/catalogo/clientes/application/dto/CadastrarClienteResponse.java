package com.pltva.catalogo.clientes.application.dto;

import com.pltva.catalogo.clientes.domain.enums.StatusCliente;

import java.time.Instant;

public record CadastrarClienteResponse(
        String nome,
        String documento,
        String telefone,
        StatusCliente status,
        Instant dataCriacao,
        Instant dataAtualizacao) {}
