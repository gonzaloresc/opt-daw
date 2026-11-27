package com.act2.act2.model;

@Entity
@Table
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Contrato {

    private UUID id;
    private String codigoContrato;
    private String email;
    private LocalDate FechaFirma;
    private BigDecimal costeTotal;
    private Integer kilometrajeMaximo;
    private String descripcion;
    private Categoria categoria;
    private Boolean aceptado = false;

}
