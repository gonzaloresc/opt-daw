package com.simulacro.ej1.service;

import com.simulacro.ej1.model.Medico;
import com.simulacro.ej1.repository.MedicoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoService {

    @Autowired
    private MedicoRepository medicoRepository;

    // Añadir medico
    public Medico registrar(Medico medico){
        return medicoRepository.save(medico);
    }

    // Buscar por especialidad
    public List<Medico> buscarPorEspecialidad(String especialidad) {
        return medicoRepository.findByEspecialidadIgnoreCase(especialidad);
    }

}
