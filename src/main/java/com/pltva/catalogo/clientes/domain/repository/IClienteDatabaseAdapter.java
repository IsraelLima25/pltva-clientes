package com.pltva.catalogo.clientes.domain.repository;

import com.pltva.catalogo.clientes.domain.entity.Cliente;

public interface IClienteDatabaseAdapter {

    Cliente save(Cliente cliente);

    boolean existsByDocumento(String documento);
}
