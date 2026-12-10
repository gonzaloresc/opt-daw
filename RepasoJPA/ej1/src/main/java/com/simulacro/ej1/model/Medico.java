package com.simulacro.ej1.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "medico")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Medico {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false)
    @NotBlank
    private String nombre;

    @Column (nullable = false)
    @NotBlank
    private String especialidad;

    @OneToMany(mappedBy = "medico")
    @JsonIgnoreProperties("medico")
    private List<Cita> citas = new ArrayList<>();


}
