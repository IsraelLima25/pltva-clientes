package com.pltva.catalogo.clientes.domain.usecase;

import com.pltva.catalogo.clientes.application.dto.AtualizarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.AtualizarClienteResponse;

public interface IAtualizarClienteUseCase {

    AtualizarClienteResponse execute(String documento, AtualizarClienteRequest request);
}
