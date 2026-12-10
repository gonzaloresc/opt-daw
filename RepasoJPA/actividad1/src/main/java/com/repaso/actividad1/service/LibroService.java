package com.repaso.actividad1.service;

import com.repaso.actividad1.model.Libro;
import com.repaso.actividad1.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    // Crear
    public Libro crear(Libro libro) {
        return libroRepository.save(libro);
    }

    // Mostrar todos
    public List<Libro> listar() {
        return libroRepository.findAll();
    }

}
