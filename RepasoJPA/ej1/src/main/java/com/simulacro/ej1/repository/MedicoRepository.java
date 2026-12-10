package com.simulacro.ej1.repository;

import com.simulacro.ej1.model.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MedicoRepository extends JpaRepository<Medico, Long> {

    List<Medico> findByEspecialidadIgnoreCase(String especialidad);

}
