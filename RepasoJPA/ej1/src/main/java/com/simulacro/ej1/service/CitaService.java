package com.simulacro.ej1.service;

import com.simulacro.ej1.dto.CitaRequestDto;
import com.simulacro.ej1.exception.CitaOcupadaException;
import com.simulacro.ej1.exception.RecursoNoEncontradoException;
import com.simulacro.ej1.model.Cita;
import com.simulacro.ej1.model.Medico;
import com.simulacro.ej1.model.Paciente;
import com.simulacro.ej1.repository.CitaRepository;
import com.simulacro.ej1.repository.MedicoRepository;
import com.simulacro.ej1.repository.PacienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CitaService {

    @Autowired
    private CitaRepository citaRepository;

    @Autowired
    private PacienteRepository pacienteRepository;

    @Autowired
    private MedicoRepository medicoRepository;

    public Cita agendar(CitaRequestDto dto) {

        Paciente paciente = pacienteRepository.findById(dto.getPacienteId()).orElseThrow(() -> new RecursoNoEncontradoException("No existe el paciente"));

        Medico medico = medicoRepository.findById(dto.getMedicoId()).orElseThrow(()-> new RecursoNoEncontradoException("No existe el médico"));

        if (citaRepository.existsByMedicoIdAndFechaHora(medico.getId(), dto.getFechaHora())) {
            throw new CitaOcupadaException("El medico " + medico.getNombre() + " ya tiene una cita");
        }

        Cita cita = new Cita();
        cita.setPaciente(paciente);
        cita.setMedico(medico);
        cita.setFechaHora(dto.getFechaHora());
        cita.setMotivo(dto.getMotivo());

        return citaRepository.save(cita);
    }

    public void cancelar (Long id){
        if (!citaRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("No existe la cita " +id);
        }
        citaRepository.deleteById(id);
    }

    public Cita actualizarMotivo(Long id, String motivo){
        Cita cita = citaRepository.findById(id).orElseThrow(() -> new RecursoNoEncontradoException("No existe la cita"));

        cita.setMotivo(motivo);
        return citaRepository.save(cita);
    }

    public List<Cita> citas (Long pacienteId){
        if (!pacienteRepository.existsById(pacienteId)) {
            throw new RecursoNoEncontradoException("No existe el paciente");
        }
        return citaRepository.findByPacienteIdOrderByFechaHoraAsc(pacienteId);
    }


}
