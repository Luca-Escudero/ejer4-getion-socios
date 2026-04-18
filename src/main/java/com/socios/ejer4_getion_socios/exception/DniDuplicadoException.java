package com.socios.ejer4_getion_socios.exception;

 
public class DniDuplicadoException extends RuntimeException {
    public DniDuplicadoException() {
        super("El DNI ingresado ya se encuentra registrado en el sistema.");
    }
}