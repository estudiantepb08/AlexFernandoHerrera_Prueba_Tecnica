package com.company.poliza.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "riesgos")
public class Riesgo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long polizaId;

    private String estado;
}