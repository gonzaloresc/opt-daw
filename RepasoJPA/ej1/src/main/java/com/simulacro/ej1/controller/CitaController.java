package com.simulacro.ej1.controller;

import com.simulacro.ej1.dto.CitaRequestDto;
import com.simulacro.ej1.dto.MotivoRequestDto;
import com.simulacro.ej1.model.Cita;
import com.simulacro.ej1.service.CitaService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/citas")
public class CitaController {

    @Autowired
    private CitaService citaService;

    @PostMapping
    public ResponseEntity<Cita> agendar(@Valid @RequestBody CitaRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(citaService.agendar(dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancelar(@PathVariable Long id) {
        citaService.cancelar(id);
        return ResponseEntity.noContent().build();
    }


    @PatchMapping("/{id}/motivo")
    public ResponseEntity<Cita> actualizarMotivo(@PathVariable Long id, @Valid @RequestBody MotivoRequestDto dto) {
        return ResponseEntity.ok(citaService.actualizarMotivo(id,dto.getMotivo()));
    }

    @GetMapping("/paciente/{pacienteId}")
    public ResponseEntity<List<Cita>> dePaciente(@PathVariable Long pacienteId) {
        return ResponseEntity.ok(citaService.citas(pacienteId));
    }


}
