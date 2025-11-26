package com.example.msb.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.msb.entity.EntityB;

@Repository
public interface EntityBRepository extends JpaRepository<EntityB, Integer> {
    
}