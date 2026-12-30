package com.pltva.catalogo.clientes.domain.usecase;

import com.pltva.catalogo.clientes.application.dto.CadastrarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteResponse;

public interface ICadastrarClienteUseCase {

    CadastrarClienteResponse execute(CadastrarClienteRequest request);
}
