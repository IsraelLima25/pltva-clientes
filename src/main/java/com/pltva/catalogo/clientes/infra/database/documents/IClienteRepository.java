package com.pltva.catalogo.clientes.infra.database.documents;

import java.util.Optional;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface IClienteRepository extends MongoRepository<ClienteDocument, String> {

    Optional<ClienteDocument> findByDocumento(String documento);

    boolean existsByDocumento(String documento);
}
