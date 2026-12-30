package com.pltva.catalogo.clientes.application.usecase;

import com.pltva.catalogo.clientes.application.dto.BuscarClienteResponse;
import com.pltva.catalogo.clientes.application.exception.DocumentException;
import com.pltva.catalogo.clientes.application.exception.RecursoNaoEncontradoException;
import com.pltva.catalogo.clientes.application.mapper.ClienteMapper;
import com.pltva.catalogo.clientes.domain.repository.IClienteDatabaseAdapter;
import com.pltva.catalogo.clientes.domain.usecase.IBuscarClientePorDocumentoUseCase;
import com.pltva.catalogo.clientes.utils.validators.DocumentoUtil;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class BuscarClientePorDocumetoUseCase implements IBuscarClientePorDocumentoUseCase {

    private final IClienteDatabaseAdapter clienteDatabaseAdapter;
    private final ClienteMapper mapper;

    @Override
    public BuscarClienteResponse execute(String documento) {

        if(!DocumentoUtil.isValid(documento)){
            throw new DocumentException("Documento inválido para busca");
        }

        var cliente = clienteDatabaseAdapter.findByDocumento(documento)
                        .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado"));
        return mapper.toBuscarClienteResponse(cliente);

    }
}
