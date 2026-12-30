package com.pltva.catalogo.clientes.application.dto;

import com.pltva.catalogo.clientes.utils.validators.CpfCnpj;
import com.pltva.catalogo.clientes.utils.validators.Telefone;
import jakarta.validation.constraints.NotBlank;

public record CadastrarClienteRequest(
        @NotBlank String nome, @CpfCnpj String documento, @Telefone String telefone) {}
