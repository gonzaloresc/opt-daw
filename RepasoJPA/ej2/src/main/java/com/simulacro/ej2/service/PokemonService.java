package com.simulacro.ej2.service;

import com.simulacro.ej2.dto.CapturaResponseDto;
import com.simulacro.ej2.exception.RecursoNoEncontradoException;
import com.simulacro.ej2.model.Captura;
import com.simulacro.ej2.model.Pokemon;
import com.simulacro.ej2.model.Tipo;
import com.simulacro.ej2.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PokemonService {

    @Autowired
    private PokemonRepository pokemonRepository;

    public List<Pokemon> pokemons(Tipo tipo){
        return pokemonRepository.findByTipo(tipo);
    }

}
