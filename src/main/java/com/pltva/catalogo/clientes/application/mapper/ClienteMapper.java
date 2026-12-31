package com.pltva.catalogo.clientes.application.mapper;

import com.pltva.catalogo.clientes.application.dto.AtualizarClienteResponse;
import com.pltva.catalogo.clientes.application.dto.BuscarClienteResponse;
import com.pltva.catalogo.clientes.application.dto.CadastrarClienteResponse;
import com.pltva.catalogo.clientes.domain.entity.Cliente;
import com.pltva.catalogo.clientes.domain.entity.vo.Documento;
import com.pltva.catalogo.clientes.domain.entity.vo.Telefone;
import com.pltva.catalogo.clientes.infra.database.documents.ClienteDocument;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteDocument toClienteDocument(Cliente cliente) {
        return new ClienteDocument(
                cliente.getId(),
                cliente.getNome(),
                cliente.getDocumento().getNumero(),
                cliente.getStatus(),
                cliente.getTelefone().getNumero(),
                cliente.getDataCriacao(),
                cliente.getDataAtualizacao(),
                cliente.getVersao());
    }

    public Cliente toClienteDomain(ClienteDocument documento) {
        return Cliente.clienteExistente(
                documento.getId(),
                documento.getNome(),
                new Documento(documento.getDocumento()),
                new Telefone(documento.getTelefone()),
                documento.getStatusCliente(),
                documento.getDataCriacao(),
                documento.getDataAtualizacao(),
                documento.getVersao());
    }

    public CadastrarClienteResponse toCadastrarClienteResponse(Cliente cliente) {
        return new CadastrarClienteResponse(
                cliente.getNome(),
                cliente.getDocumento().getNumero(),
                cliente.getTelefone().getNumero(),
                cliente.getStatus(),
                cliente.getDataCriacao(),
                cliente.getDataAtualizacao());
    }

    public BuscarClienteResponse toBuscarClienteResponse(Cliente cliente) {
        return new BuscarClienteResponse(
                cliente.getNome(),
                cliente.getDocumento().getNumero(),
                cliente.getTelefone().getNumero(),
                cliente.getStatus());
    }

    public AtualizarClienteResponse toAtualizarClienteResponse(Cliente cliente) {
        return new AtualizarClienteResponse(
                cliente.getNome(),
                cliente.getDocumento().getNumero(),
                cliente.getTelefone().getNumero(),
                cliente.getStatus(),
                cliente.getDataCriacao(),
                cliente.getDataAtualizacao()
        );
    }
}
