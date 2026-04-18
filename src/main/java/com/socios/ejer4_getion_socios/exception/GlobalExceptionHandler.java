package com.socios.ejer4_getion_socios.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(DniDuplicadoException.class)
    public ResponseEntity<String> handleDniDuplicadoException(DniDuplicadoException ex) {
        return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(ex.getMessage());
    }

    
    @ExceptionHandler(SocioNoEncontradoException.class)
    public ResponseEntity<String> handleSocioNoEncontrado(SocioNoEncontradoException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
    }
}
