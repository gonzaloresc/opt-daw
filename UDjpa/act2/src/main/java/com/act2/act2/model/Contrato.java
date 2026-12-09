package com.act2.act2.model;


import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;


public class Contrato {

    private UUID id;
    private String codigoContrato;
    private String email;
    private String FechaFirma;
    private BigDecimal costeTotal;
    private Integer kilometrajeMaximo;
    private String descripcion;
    private Categoria categoria;
    private Boolean aceptado = false;

}
