package com.pltva.catalogo.clientes.infra.database.documents;

import com.pltva.catalogo.clientes.domain.enums.StatusCliente;
import java.time.Instant;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "Clientes")
@Getter
@NoArgsConstructor
public class ClienteDocument {

    @Id private String id;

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

    @Version
    @Field("versao")
    private Long versao;

    public ClienteDocument(
            String nome,
            String documento,
            StatusCliente statusCliente,
            String telefone,
            Instant dataCriacao,
            Instant dataAtualizacao) {
        this.nome = nome;
        this.documento = documento;
        this.statusCliente = statusCliente;
        this.telefone = telefone;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
    }

    public ClienteDocument(
            String id,
            String nome,
            String documento,
            StatusCliente statusCliente,
            String telefone,
            Instant dataCriacao,
            Instant dataAtualizacao,
            Long versao) {
        this.id = id;
        this.nome = nome;
        this.documento = documento;
        this.statusCliente = statusCliente;
        this.telefone = telefone;
        this.dataCriacao = dataCriacao;
        this.dataAtualizacao = dataAtualizacao;
        this.versao = versao;
    }
}
