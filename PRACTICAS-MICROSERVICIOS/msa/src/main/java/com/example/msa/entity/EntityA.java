package com.example.msa.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "EntityA")
@Data
public class EntityA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_EntityA")
    private Integer idEntityA;

    @Column(name = "Nombre")
    private String nombre;
}