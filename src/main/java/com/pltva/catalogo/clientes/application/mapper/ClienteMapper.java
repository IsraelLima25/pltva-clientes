package com.pltva.catalogo.clientes.application.mapper;

import com.pltva.catalogo.clientes.application.dto.CadastrarClienteResponse;
import com.pltva.catalogo.clientes.domain.entity.Cliente;
import com.pltva.catalogo.clientes.domain.entity.vo.Documento;
import com.pltva.catalogo.clientes.domain.entity.vo.Telefone;
import com.pltva.catalogo.clientes.infra.database.documents.ClienteDocument;

import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public ClienteDocument toClienteDocument(Cliente cliente) {
        ClienteDocument documento = new ClienteDocument();
        documento.setId(cliente.getId());
        documento.setNome(cliente.getNome());
        documento.setDocumento(cliente.getDocumento().getNumero());
        documento.setTelefone(cliente.getTelefone().getNumero());
        documento.setStatusCliente(cliente.getStatus());
        return documento;
    }

    public Cliente toClienteDomain(ClienteDocument documento) {
        return Cliente.clienteExistente(
                documento.getId(),
                documento.getNome(),
                new Documento(documento.getDocumento()),
                new Telefone(documento.getTelefone()),
                documento.getStatusCliente(),
                documento.getDataCriacao());
    }

    public CadastrarClienteResponse toClienteResponse(Cliente cliente) {
        return new CadastrarClienteResponse(
                cliente.getNome(),
                cliente.getDocumento().getNumero(),
                cliente.getTelefone().getNumero(),
                cliente.getStatus(),
                cliente.getDataCriacao(),
                cliente.getDataAtualizacao());
    }
}
