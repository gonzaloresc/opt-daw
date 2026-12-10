package com.simulacro.ej1.controller;

import com.simulacro.ej1.model.Medico;
import com.simulacro.ej1.service.MedicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/medicos")
public class MedicoController {

    @Autowired
    private MedicoService medicoService;

    @PostMapping
    public ResponseEntity<Medico> crear(@Valid @RequestBody Medico medico) {
        return ResponseEntity.status(HttpStatus.CREATED).body(medicoService.registrar(medico));
    }

    @GetMapping("/especialidad/{tipo}")
    public ResponseEntity<List<Medico>> buscarPorEspecialidad(@PathVariable String tipo) {
        return ResponseEntity.ok(medicoService.buscarPorEspecialidad(tipo));
    }
}