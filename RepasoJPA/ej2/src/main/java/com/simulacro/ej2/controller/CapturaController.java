package com.simulacro.ej2.controller;

import com.simulacro.ej2.dto.CapturaRequestDto;
import com.simulacro.ej2.dto.CapturaResponseDto;
import com.simulacro.ej2.model.Captura;
import com.simulacro.ej2.service.CapturaService;
import jakarta.validation.Valid;
import lombok.Getter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/capturas")
public class CapturaController {

    @Autowired
    private CapturaService capturaService;

    @PostMapping
    public ResponseEntity<CapturaResponseDto> registrarCaptura(@Valid @RequestBody CapturaRequestDto capturaRequestDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(capturaService.registrarCaptura(capturaRequestDto));
    }

    @GetMapping("/entrenador/{id}")
    public List<CapturaResponseDto> capturasEntrenador(@PathVariable Long id){
        return capturaService.capturasEntrenador(id);
    }

    @GetMapping("/entrenador/{id}/total")
    public ResponseEntity<Long> contarCapturas(@PathVariable Long id){
        return ResponseEntity.status(HttpStatus.OK).body(capturaService.contarCapturas(id));
    }

}
