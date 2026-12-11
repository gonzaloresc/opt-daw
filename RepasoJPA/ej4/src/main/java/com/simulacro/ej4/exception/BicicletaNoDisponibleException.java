package com.simulacro.ej4.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

public class BicicletaNoDisponibleException extends ResponseStatusException {
    public BicicletaNoDisponibleException(String message) {
        super(HttpStatus.CONFLICT,message);
    }
}
