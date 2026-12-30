package com.pltva.catalogo.clientes.application.exception;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class FieldError {

    private String campo;
    private String mensagem;
}
