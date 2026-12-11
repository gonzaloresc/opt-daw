package com.simulacro.ej4.dto;

import com.simulacro.ej4.model.Tipo;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AlquilerResponseDto {

    private Long id;
    private String nombreUsuario;
    private Tipo modeloBicicleta;
    private LocalDateTime fechaInicio;
    private LocalDateTime fechaFin;

}
