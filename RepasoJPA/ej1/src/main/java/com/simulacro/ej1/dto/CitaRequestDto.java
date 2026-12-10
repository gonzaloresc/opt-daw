package com.simulacro.ej1.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CitaRequestDto {

    @NotNull(message = "Paciente obligatorio")
    private Long pacienteId;

    @NotNull(message = "Medico obligatorio")
    private Long medicoId;

    @NotNull(message = "Fecha y hora obligatorias")
    @Future(message = "La cita tiene que ser en un futuro")
    private LocalDateTime fechaHora;

    private String motivo;

}
