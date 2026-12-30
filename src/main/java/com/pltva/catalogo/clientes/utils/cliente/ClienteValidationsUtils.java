package com.pltva.catalogo.clientes.utils.cliente;

import com.pltva.catalogo.clientes.application.exception.RecursoDuplicadoException;
import com.pltva.catalogo.clientes.domain.repository.IClienteDatabaseAdapter;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@AllArgsConstructor
public class ClienteValidationsUtils {

    private final IClienteDatabaseAdapter clienteDatabaseAdapter;

    public void validarClienteDuplicadoAoCriar(String documento) {
        if (clienteDatabaseAdapter.existsByDocumento(documento)) {
            throw new RecursoDuplicadoException("Já existe um cliente com o documento informado");
        }
    }
}
