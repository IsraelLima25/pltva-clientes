package com.pltva.catalogo.clientes.domain.entity.vo;

import com.pltva.catalogo.clientes.domain.exception.DomainException;
import java.util.Objects;

public class Telefone {

    private final String numero;

    public Telefone(String numero) {
        if (numero == null || numero.isBlank()) {
            throw new DomainException("Telefone não pode ser vazio");
        }

        String apenasNumeros = numero.replaceAll("\\D", "");
        if (apenasNumeros.length() < 8 || apenasNumeros.length() > 11) {
            throw new DomainException("Telefone deve ter entre 8 e 11 dígitos");
        }
        this.numero = apenasNumeros;
    }

    public String getNumero() {
        return numero;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Telefone telefone = (Telefone) o;
        return Objects.equals(numero, telefone.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numero);
    }
}
