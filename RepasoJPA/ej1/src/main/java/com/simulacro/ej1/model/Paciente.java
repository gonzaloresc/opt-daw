package com.simulacro.ej1.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "paciente")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Paciente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column (nullable = false)
    @NotBlank
    @Size(min = 3)
    private String nombre;

    @Column (nullable = false, unique = true)
    @NotBlank
    private String dni;

    @OneToMany(mappedBy = "paciente")
    @JsonIgnoreProperties("paciente")
    private List<Cita> citas = new ArrayList<>();

}
