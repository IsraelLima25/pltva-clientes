package com.pltva.catalogo.clientes.application.usecase;

import com.pltva.catalogo.clientes.application.dto.AtualizarClienteRequest;
import com.pltva.catalogo.clientes.application.dto.AtualizarClienteResponse;
import com.pltva.catalogo.clientes.application.exception.ConflitoException;
import com.pltva.catalogo.clientes.application.exception.DocumentException;
import com.pltva.catalogo.clientes.application.exception.RecursoDuplicadoException;
import com.pltva.catalogo.clientes.application.exception.RecursoNaoEncontradoException;
import com.pltva.catalogo.clientes.application.mapper.ClienteMapper;
import com.pltva.catalogo.clientes.domain.entity.Cliente;
import com.pltva.catalogo.clientes.domain.entity.vo.Documento;
import com.pltva.catalogo.clientes.domain.entity.vo.Telefone;
import com.pltva.catalogo.clientes.domain.repository.IClienteDatabaseAdapter;
import com.pltva.catalogo.clientes.domain.usecase.IAtualizarClienteUseCase;
import com.pltva.catalogo.clientes.utils.validators.DocumentoUtil;
import lombok.AllArgsConstructor;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class AtualizarClienteUseCase implements IAtualizarClienteUseCase {

    private final IClienteDatabaseAdapter clienteDatabaseAdapter;
    private final ClienteMapper mapper;

    @Override
    public AtualizarClienteResponse execute(String documento, AtualizarClienteRequest request) {

        if(!DocumentoUtil.isValid(documento)){
            throw new DocumentException("Documento inválido");
        }

        var cliente = clienteDatabaseAdapter.findByDocumento(documento)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado"));

        cliente.atualizar(request.nome(), new Documento(request.documento()), new Telefone(request.telefone()), cliente.getVersao());

        try{
            Cliente clienteAtualizado = clienteDatabaseAdapter.save(cliente);
            return mapper.toAtualizarClienteResponse(clienteAtualizado);
        }catch (OptimisticLockingFailureException optimisticLockingFailureException){
            throw new ConflitoException("O cliente foi alterado por outra requisição. Consulte e tente novamente");
        }catch (DuplicateKeyException exception) {
            throw new RecursoDuplicadoException("Já existe um cliente com o documento informado");
        }
    }
}
