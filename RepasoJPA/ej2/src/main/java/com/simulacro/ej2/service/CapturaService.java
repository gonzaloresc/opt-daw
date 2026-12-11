package com.simulacro.ej2.service;

import com.simulacro.ej2.dto.CapturaRequestDto;
import com.simulacro.ej2.dto.CapturaResponseDto;
import com.simulacro.ej2.exception.LimiteCapturasException;
import com.simulacro.ej2.exception.RecursoNoEncontradoException;
import com.simulacro.ej2.model.Captura;
import com.simulacro.ej2.model.Entrenador;
import com.simulacro.ej2.model.Pokemon;
import com.simulacro.ej2.repository.CapturaRepository;
import com.simulacro.ej2.repository.EntrenadorRepository;
import com.simulacro.ej2.repository.PokemonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class CapturaService {

    @Autowired
    private CapturaRepository capturaRepository;

    @Autowired
    private EntrenadorRepository entrenadorRepository;

    @Autowired
    private PokemonRepository pokemonRepository;

    public CapturaResponseDto registrarCaptura(CapturaRequestDto dto){
        Entrenador entrenador = entrenadorRepository.findById(dto.getEntrenadorId())
                .orElseThrow(() -> new RecursoNoEncontradoException("El entrenador no existe"));

        Pokemon pokemon = pokemonRepository.findById(dto.getPokemonId())
                .orElseThrow(() -> new RecursoNoEncontradoException("El pokemon no existe"));

        if (capturaRepository.countByEntrenadorId(dto.getEntrenadorId()) >= 6){
            throw new LimiteCapturasException("Ya tiene 6 capturas");
        }

        Captura captura = new Captura();
        captura.setEntrenador(entrenador);
        captura.setPokemon(pokemon);
        captura.setMote(dto.getMote());
        captura.setFechaCaptura(LocalDateTime.now());

        return convertirDTO(capturaRepository.save(captura));
    }

    public List<CapturaResponseDto> capturasEntrenador(Long entrenadorId){

        if (!entrenadorRepository.existsById(entrenadorId)){
            throw new RecursoNoEncontradoException("El entrenador no existe");
        }

        List<CapturaResponseDto> respuesta = new ArrayList<>();
        for (Captura c : capturaRepository.findByEntrenadorId(entrenadorId)){
            respuesta.add(convertirDTO(c));
        }

        return respuesta;
    }

    public Long contarCapturas(Long entrenadorId){

        if (!entrenadorRepository.existsById(entrenadorId)){
            throw new RecursoNoEncontradoException("El entrenador no existe");
        }

        return capturaRepository.countByEntrenadorId(entrenadorId);
    }

    private CapturaResponseDto convertirDTO(Captura captura){
        return new CapturaResponseDto(
                captura.getId(),
                captura.getEntrenador().getNombre(),
                captura.getPokemon().getNombre(),
                captura.getFechaCaptura(),
                captura.getMote()
        );
    }

}
