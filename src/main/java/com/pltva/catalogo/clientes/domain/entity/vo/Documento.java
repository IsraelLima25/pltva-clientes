package com.pltva.catalogo.clientes.domain.entity.vo;

import com.pltva.catalogo.clientes.domain.exception.DomainException;
import java.util.Objects;

public class Documento {

    private final String numero;

    public Documento(String numero) {
        if (numero == null || numero.isBlank()) {
            throw new DomainException("Documento não pode ser vazio");
        }
        String apenasNumeros = numero.replaceAll("\\D", "");
        if (apenasNumeros.length() == 11) {
            if (!validaCPF(apenasNumeros)) {
                throw new DomainException("CPF inválido");
            }
        } else if (apenasNumeros.length() == 14) {
            if (!validaCNPJ(apenasNumeros)) {
                throw new DomainException("CNPJ inválido");
            }
        } else {
            throw new DomainException("Documento deve ser CPF (11 dígitos) ou CNPJ (14 dígitos)");
        }
        this.numero = apenasNumeros;
    }

    public String getNumero() {
        return numero;
    }

    private boolean validaCPF(String cpf) {
        if (cpf == null || cpf.length() != 11 || cpf.matches("(\\d)\\1{10}")) {
            return false; // inválido se não tiver 11 dígitos ou todos iguais
        }

        try {
            int soma = 0;
            for (int i = 0; i < 9; i++) {
                soma += (cpf.charAt(i) - '0') * (10 - i);
            }
            int digito1 = 11 - (soma % 11);
            if (digito1 >= 10) digito1 = 0;

            soma = 0;
            for (int i = 0; i < 10; i++) {
                soma += (cpf.charAt(i) - '0') * (11 - i);
            }
            int digito2 = 11 - (soma % 11);
            if (digito2 >= 10) digito2 = 0;

            return digito1 == (cpf.charAt(9) - '0') && digito2 == (cpf.charAt(10) - '0');
        } catch (NumberFormatException e) {
            return false;
        }
    }

    private boolean validaCNPJ(String cnpj) {
        if (cnpj == null || cnpj.length() != 14 || cnpj.matches("(\\d)\\1{13}")) {
            return false; // inválido se não tiver 14 dígitos ou todos iguais
        }

        try {
            int[] pesos1 = {5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};
            int[] pesos2 = {6, 5, 4, 3, 2, 9, 8, 7, 6, 5, 4, 3, 2};

            int soma = 0;
            for (int i = 0; i < 12; i++) {
                soma += (cnpj.charAt(i) - '0') * pesos1[i];
            }
            int digito1 = soma % 11;
            digito1 = (digito1 < 2) ? 0 : 11 - digito1;

            soma = 0;
            for (int i = 0; i < 13; i++) {
                soma += (cnpj.charAt(i) - '0') * pesos2[i];
            }
            int digito2 = soma % 11;
            digito2 = (digito2 < 2) ? 0 : 11 - digito2;

            return digito1 == (cnpj.charAt(12) - '0') && digito2 == (cnpj.charAt(13) - '0');
        } catch (NumberFormatException e) {
            return false;
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Documento documento = (Documento) o;
        return Objects.equals(numero, documento.numero);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(numero);
    }
}
