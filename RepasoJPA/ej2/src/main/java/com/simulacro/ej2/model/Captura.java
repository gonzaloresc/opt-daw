package com.simulacro.ej2.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "Captura")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Captura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime fechaCaptura;

    private String mote;

    @ManyToOne
    @JoinColumn(name = "Entrenador_id", nullable = false)
    private Entrenador entrenador;

    @ManyToOne
    @JoinColumn(name = "Pokemon_id", nullable = false)
    private Pokemon pokemon;

}

