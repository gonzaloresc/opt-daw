package com.simulacro.ej3.dto;

import com.simulacro.ej3.model.Estado;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PedidoResponseDto {

    private Long id;
    private String nombreProducto;
    private Integer cantidad;
    private BigDecimal coste;
    private Estado estado;
    private LocalDateTime fecha;

}
