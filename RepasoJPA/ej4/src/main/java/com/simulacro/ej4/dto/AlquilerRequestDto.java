package com.simulacro.ej4.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AlquilerRequestDto {

    @NotNull(message = "El usuario no puede ir vacio")
    private Long usuarioId;

    @NotNull(message = "Debes indicar la bicicleta")
    private Long bicicletaId;

}
