package com.example.msb.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "EntityBtoEntityA")
@Data
public class EntityBtoEntityA {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "EntityB_Id")
    private EntityB entityB;

    @Column(name = "EntityA_Id")
    private Integer entityAId;
}