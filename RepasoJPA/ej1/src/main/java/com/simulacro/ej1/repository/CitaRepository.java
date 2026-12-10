package com.simulacro.ej1.repository;

import com.simulacro.ej1.model.Cita;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface CitaRepository extends JpaRepository<Cita, Long> {

    boolean existsByMedicoIdAndFechaHora(Long medicoId, LocalDateTime fechaHora);

    List<Cita> findByPacienteIdOrderByFechaHoraAsc(Long pacienteId);
}
