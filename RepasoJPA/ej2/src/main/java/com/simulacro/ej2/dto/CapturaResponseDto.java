package com.simulacro.ej2.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CapturaResponseDto {

    private Long id;
    private String nombreEntrenador;
    private String nombrePokemon;
    private LocalDateTime fechaCaptura;
    private String mote;

}
