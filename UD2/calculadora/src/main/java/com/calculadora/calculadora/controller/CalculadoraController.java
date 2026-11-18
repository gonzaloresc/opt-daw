package com.calculadora.calculadora.controller;

import com.calculadora.calculadora.service.OperacionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class CalculadoraController {

    @Autowired
    OperacionService operacionService;

    @GetMapping("calculadora/{operacion}/{numero1}/{numero2}")
    public ResponseEntity<?> calcular(
            @PathVariable String operacion,
            @PathVariable Float numero1,
            @PathVariable Float numero2
    ){
        return ResponseEntity.ok(operacionService.calcular(operacion, numero1, numero2));
    }

}
