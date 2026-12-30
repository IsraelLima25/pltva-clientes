package com.pltva.catalogo.clientes.utils.validators;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

@Documented
@Constraint(validatedBy = TelefoneValidator.class)
@Target({ElementType.FIELD, ElementType.PARAMETER})
@Retention(RetentionPolicy.RUNTIME)
public @interface Telefone {

    String message() default "{com.pltva.catalogo-clientes.telefone-invalido}";

    Class<?>[] groups() default {};

    Class<? extends Payload>[] payload() default {};
}
