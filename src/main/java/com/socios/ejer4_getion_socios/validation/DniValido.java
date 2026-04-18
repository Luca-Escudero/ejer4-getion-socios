package com.socios.ejer4_getion_socios.validation;

import jakarta.validation.Payload;

public @interface DniValido {

    String message() default "El DNI debe contener entre 7 y 8 dígitos numéricos sin puntos ni espacios";

    Class<?>[] groups() default {};

    
    Class<? extends Payload>[] payload() default {};
}
