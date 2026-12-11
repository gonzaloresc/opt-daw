package com.simulacro.ej3.dto;

import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PedidoRequestDto {

    private Long productoId;

    @Positive (message = "La cantidad debe ser mayor a 0")
    private Integer cantidad;

}
