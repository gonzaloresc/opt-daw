package com.repaso.actividad1.controller;

import com.repaso.actividad1.model.Libro;
import com.repaso.actividad1.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @PostMapping
    public ResponseEntity<Libro> crear(@Valid @RequestBody Libro libro){
        return ResponseEntity.status(HttpStatus.CREATED).body(libroService.crear(libro));
    }

    @GetMapping
    public List<Libro> listar() {
        return libroService.listar();
    }

}
