package com.pltva.catalogo.clientes.domain.entity;

import com.pltva.catalogo.clientes.domain.entity.vo.Documento;
import com.pltva.catalogo.clientes.domain.entity.vo.Telefone;
import com.pltva.catalogo.clientes.domain.enums.StatusCliente;
import com.pltva.catalogo.clientes.domain.exception.DomainException;
import java.time.Instant;

public class Cliente {

    private String id;
    private String nome;
    private Documento documento;
    private Telefone telefone;
    private StatusCliente status;
    private Instant dataCriacao;
    private Instant dataAtualizacao;
    private Long versao;

    private Cliente(
            String id,
            String nome,
            Documento documento,
            Telefone telefone,
            StatusCliente status,
            Instant dataCriacao,
            Instant dataAtualizacao,
            Long versao) {
        this.id = id;
        this.nome = nome;
        this.documento = documento;
        this.telefone = telefone;
        this.status = status;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
        this.versao = versao;
        validarNome(nome);
    }

    public static Cliente novoCliente(String nome, Documento documento, Telefone telefone) {
        return new Cliente(
                null, nome, documento, telefone, StatusCliente.ATIVO, Instant.now(), Instant.now(), null);
    }

    public static Cliente clienteExistente(
            String id,
            String nome,
            Documento documento,
            Telefone telefone,
            StatusCliente status,
            Instant dataCriacao,
            Instant dataAtualizacao,
            Long versao) {
        return new Cliente(id, nome, documento, telefone, status, dataCriacao, dataAtualizacao, versao);
    }

    public void atualizar(String nome, Documento documento, Telefone telefone, Long versao) {
        validarNome(nome);
        this.nome = nome;
        this.documento = documento;
        this.telefone = telefone;
        this.dataAtualizacao = Instant.now();
        this.versao = versao;
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new DomainException("Nome do cliente não pode ser vazio");
        }
    }

    public void ativar() {
        this.status = StatusCliente.ATIVO;
    }

    public void desativar() {
        this.status = StatusCliente.INATIVO;
    }

    public String getNome() {
        return nome;
    }

    public Documento getDocumento() {
        return documento;
    }

    public Telefone getTelefone() {
        return telefone;
    }

    public StatusCliente getStatus() {
        return status;
    }

    public String getId() {
        return id;
    }

    public Instant getDataAtualizacao() {
        return dataAtualizacao;
    }

    public Instant getDataCriacao() {
        return dataCriacao;
    }

    public Long getVersao() {
        return versao;
    }
}
