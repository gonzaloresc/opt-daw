package com.simulacro.ej2.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CapturaRequestDto {

    @NotNull(message = "El entrenador no puede ser nulo")
    private Long entrenadorId;

    @NotNull(message = "El pokemon no puede ser nulo")
    private Long pokemonId;

    private String mote;

}
