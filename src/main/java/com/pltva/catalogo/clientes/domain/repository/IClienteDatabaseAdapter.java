package com.pltva.catalogo.clientes.domain.repository;

import com.pltva.catalogo.clientes.domain.entity.Cliente;

import java.util.Optional;

public interface IClienteDatabaseAdapter {

    Cliente save(Cliente cliente);

    boolean existsByDocumento(String documento);

    Optional<Cliente> findByDocumento(String documento);
}
