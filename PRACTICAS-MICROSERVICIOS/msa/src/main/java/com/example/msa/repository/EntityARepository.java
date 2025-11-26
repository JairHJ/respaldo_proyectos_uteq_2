package com.example.msa.repository;

import com.example.msa.entity.EntityA;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EntityARepository extends JpaRepository<EntityA, Integer> {
}