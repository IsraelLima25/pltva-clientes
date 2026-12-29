package com.pltva.catalogo.clientes.infra.database.documents;

import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.Optional;

public interface IClienteRepository extends MongoRepository<ClienteDocument, String> {

    Optional<ClienteDocument> findByDocumento(String documento);
    boolean existsByDocumento(String documento);
}
