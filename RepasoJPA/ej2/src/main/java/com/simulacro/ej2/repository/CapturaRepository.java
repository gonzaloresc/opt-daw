package com.simulacro.ej2.repository;

import com.simulacro.ej2.model.Captura;
import com.simulacro.ej2.model.Entrenador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CapturaRepository extends JpaRepository<Captura, Long> {
    List<Captura> findByEntrenadorId(Long entrenadorId);
    Long countByEntrenadorId(Long entrenadorId);
}
