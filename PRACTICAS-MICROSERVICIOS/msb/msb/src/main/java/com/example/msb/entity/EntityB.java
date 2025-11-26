package com.example.msb.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "EntityB")
@Data
public class EntityB {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id_EntityB")
    private Integer idEntityB;

    @Column(name = "Nombre")
    private String nombre;

    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true, mappedBy = "entityB")
    private List<EntityBtoEntityA> entityBtoEntityAList = new ArrayList<>();
}