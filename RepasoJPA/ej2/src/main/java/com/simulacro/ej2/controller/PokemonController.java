package com.simulacro.ej2.controller;

import com.simulacro.ej2.dto.CapturaResponseDto;
import com.simulacro.ej2.model.Pokemon;
import com.simulacro.ej2.model.Tipo;
import com.simulacro.ej2.service.PokemonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/pokemon")
public class PokemonController {

    @Autowired
    private PokemonService pokemonService;

    @GetMapping("/tipo/{tipo}")
    public ResponseEntity<List<Pokemon>> capturasEntrenador(@PathVariable Tipo tipo){
        return ResponseEntity.status(HttpStatus.OK).body(pokemonService.pokemons(tipo));
    }

}
