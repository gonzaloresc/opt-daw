package com.simulacro.ej1.service;

import com.simulacro.ej1.model.Paciente;
import com.simulacro.ej1.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PacienteService {

    @Autowired
    private PacienteRepository pacienteRepository;

    // Registar un paciente
    public Paciente registrar(Paciente paciente){
        return pacienteRepository.save(paciente);
    }

    // Listar todos
    public List<Paciente> listarTodos() {
        return pacienteRepository.findAll();
    }

}
