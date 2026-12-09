package com.repaso.actividad4.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jdk.jfr.events.CertificateId;


@Entity
public class Artista {

    @Id

    private Long id;

    private String nombre;

    private String pais;


}
