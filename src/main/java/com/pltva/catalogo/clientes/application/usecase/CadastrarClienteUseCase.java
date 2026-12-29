package com.pltva.catalogo.clientes.application.usecase;

import com.pltva.catalogo.clientes.application.dto.CadastrarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteResponse;
import com.pltva.catalogo.clientes.application.exception.RecursoDuplicadoException;
import com.pltva.catalogo.clientes.application.mapper.ClienteMapper;
import com.pltva.catalogo.clientes.domain.entity.Cliente;
import com.pltva.catalogo.clientes.domain.entity.vo.Documento;
import com.pltva.catalogo.clientes.domain.entity.vo.Telefone;
import com.pltva.catalogo.clientes.domain.repository.IClienteDatabaseAdapter;
import com.pltva.catalogo.clientes.domain.usecase.ICadastrarClienteUseCase;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class CadastrarClienteUseCase implements ICadastrarClienteUseCase {

    private final IClienteDatabaseAdapter clienteDatabaseAdapter;
    private final ClienteMapper mapper;

    @Override
    public CadastrarClienteResponse execute(CadastrarClienteRequest request) {

        validarClienteDuplicadoAoCriar(request.documento());

        var novoCliente =
                Cliente.novoCliente(
                        request.nome(),
                        new Documento(request.documento()),
                        new Telefone(request.telefone()));

        Cliente clienteSalvo = clienteDatabaseAdapter.save(novoCliente);

        return mapper.toClienteResponse(clienteSalvo);
    }

    private void validarClienteDuplicadoAoCriar(String documento) {
        if (clienteDatabaseAdapter.existsByDocumento(documento)) {
            throw new RecursoDuplicadoException("Já existe um cliente com o documento informado");
        }
    }
}
