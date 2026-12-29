package com.pltva.catalogo.clientes.infra.database.documents;

import com.pltva.catalogo.clientes.domain.enums.StatusCliente;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.Instant;

@Document
@Getter
@Setter
@NoArgsConstructor
public class ClienteDocument {

    @Id
    private String id;

    @Field("nome")
    private String nome;

    @Field("documento")
    @Indexed(unique = true)
    private String documento;

    @Field("status")
    private StatusCliente statusCliente;

    @Field("telefone")
    private String telefone;

    @Field("data_criacao")
    private Instant dataCriacao;

    @Field("data_atualizacao")
    private Instant dataAtualizacao;

    public ClienteDocument(String nome, String documento, String telefone) {
        this.nome = nome;
        this.documento = documento;
        this.telefone = telefone;
        this.dataCriacao = Instant.now();
        this.dataAtualizacao = Instant.now();
    }
}
