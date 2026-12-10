package com.simulacro.ej2.repository;

import com.simulacro.ej2.model.Pokemon;
import com.simulacro.ej2.model.Tipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PokemonRepository extends JpaRepository<Pokemon, Long> {
    List<Pokemon> findByTipo(Tipo tipo);
}
