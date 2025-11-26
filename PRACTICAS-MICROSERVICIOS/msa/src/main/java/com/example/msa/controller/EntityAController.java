package com.example.msa.controller;

import com.example.msa.dto.EntityADTO;
import com.example.msa.entity.EntityA;
import com.example.msa.repository.EntityARepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/entitya")
public class EntityAController {

    @Autowired
    private EntityARepository entityARepository;

    @PostMapping("/by-ids")
    public List<EntityADTO> getEntityAByIds(@RequestBody List<Integer> ids) {
        List<EntityA> entitiesA = entityARepository.findAllById(ids);
        return entitiesA.stream().map(entityA -> {
            EntityADTO dto = new EntityADTO();
            dto.setIdEntityA(entityA.getIdEntityA());
            dto.setNombre(entityA.getNombre());
            return dto;
        }).collect(Collectors.toList());
    }
}