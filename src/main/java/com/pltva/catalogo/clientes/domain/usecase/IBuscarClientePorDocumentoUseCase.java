package com.pltva.catalogo.clientes.domain.usecase;

import com.pltva.catalogo.clientes.application.dto.BuscarClienteResponse;

public interface IBuscarClientePorDocumentoUseCase {

    BuscarClienteResponse execute(String cpf);
}
