package com.pltva.catalogo.clientes.utils.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Constraint(validatedBy = {DocumentoValidator.class})
@Target({ElementType.FIELD})
@Retention(RetentionPolicy.RUNTIME)
public @interface Documento {

    String message() default "{com.pltva.catalogo-clientes.documento-invalido}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
