package com.pltva.catalogo.clientes.infra;

import com.pltva.catalogo.clientes.application.mapper.ClienteMapper;
import com.pltva.catalogo.clientes.domain.entity.Cliente;
import com.pltva.catalogo.clientes.domain.repository.IClienteDatabaseAdapter;
import com.pltva.catalogo.clientes.infra.database.documents.ClienteDocument;
import com.pltva.catalogo.clientes.infra.database.documents.IClienteRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@AllArgsConstructor
public class ClienteDatabaseAdapter implements IClienteDatabaseAdapter {

    private final ClienteMapper mapper;
    private final IClienteRepository repository;

    @Override
    public Cliente save(Cliente cliente) {
        ClienteDocument documentClienteSalvo = repository.save(mapper.toClienteDocument(cliente));
        return mapper.toClienteDomain(documentClienteSalvo);
    }

    @Override
    public boolean existsByDocumento(String documento) {
        return repository.existsByDocumento(documento);
    }

    @Override
    public Optional<Cliente> findByDocumento(String documento) {
        return repository.findByDocumento(documento)
                .map(mapper::toClienteDomain);
    }
}
