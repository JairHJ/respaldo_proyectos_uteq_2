package com.example.msb.service;

import com.example.msb.client.EntityAClient;
import com.example.msb.dto.EntityADTO;
import com.example.msb.dto.EntityBDTO;
import com.example.msb.entity.EntityB;
import com.example.msb.entity.EntityBtoEntityA;
import com.example.msb.repository.EntityBRepository;

import java.util.Set;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EntityBServiceImplement implements EntityBService {

    @Autowired
    private EntityBRepository entityBRepository;

    @Autowired
    private EntityAClient entityAClient;

    @Override
    public List<EntityBDTO> getAll() {
        List<EntityB> entitiesB = entityBRepository.findAll();
        Set<Integer> entityAIds = entitiesB.stream()
        .flatMap(p -> p.getEntityBtoEntityAList().stream().map(EntityBtoEntityA::getEntityAId))
                .collect(Collectors.toSet());
    List<EntityADTO> entityADtos = entityAIds.isEmpty() ? new ArrayList<>() : entityAClient.getEntityAByIds(new ArrayList<>(entityAIds));
        Map<Integer, EntityADTO> entityAMap = entityADtos.stream()
                .collect(Collectors.toMap(EntityADTO::getIdEntityA, d -> d));

        return entitiesB.stream()
                .map(p -> toDto(p, entityAMap))
                .collect(Collectors.toList());
    }

    @Override
    public EntityBDTO getById(Integer id) {
        Optional<EntityB> entityB = entityBRepository.findById(id);
        if (entityB.isEmpty()) {
            throw new RuntimeException("EntityB no encontrado con ID: " + id);
        }
    Set<Integer> entityAIds = entityB.get().getEntityBtoEntityAList().stream()
        .map(EntityBtoEntityA::getEntityAId)
                .collect(Collectors.toSet());
    List<EntityADTO> entityADtos = entityAIds.isEmpty() ? new ArrayList<>() : entityAClient.getEntityAByIds(new ArrayList<>(entityAIds));
        Map<Integer, EntityADTO> entityAMap = entityADtos.stream()
                .collect(Collectors.toMap(EntityADTO::getIdEntityA, d -> d));
        return toDto(entityB.get(), entityAMap);
    }

    @Override
    public EntityBDTO create(EntityBDTO entityBDTO) {
        EntityB entityB = new EntityB();
        entityB.setNombre(entityBDTO.getNombre());

        if (entityBDTO.getEntityAIds() != null && !entityBDTO.getEntityAIds().isEmpty()) {
            List<EntityBtoEntityA> entityBtoEntityAList = entityBDTO.getEntityAIds().stream().map(id -> {
                EntityBtoEntityA entityBtoEntityA = new EntityBtoEntityA();
                entityBtoEntityA.setEntityB(entityB);
                entityBtoEntityA.setEntityAId(id);
                return entityBtoEntityA;
            }).collect(Collectors.toList());
            entityB.setEntityBtoEntityAList(entityBtoEntityAList);
        }

        EntityB savedEntityB = entityBRepository.save(entityB);
        List<Integer> ids = entityBDTO.getEntityAIds();
        List<EntityADTO> entityADtos = (ids == null || ids.isEmpty()) ? new ArrayList<>() : entityAClient.getEntityAByIds(ids);
        Map<Integer, EntityADTO> entityAMap = entityADtos.stream()
                .collect(Collectors.toMap(EntityADTO::getIdEntityA, d -> d));
        return toDto(savedEntityB, entityAMap);
    }

    private EntityBDTO toDto(EntityB entityB, Map<Integer, EntityADTO> entityAMap) {
        EntityBDTO dto = new EntityBDTO();
        dto.setIdEntityB(entityB.getIdEntityB());
        dto.setNombre(entityB.getNombre());
        dto.setEntityAIds(entityB.getEntityBtoEntityAList().stream()
                .map(EntityBtoEntityA::getEntityAId)
                .collect(Collectors.toList()));
        dto.setEntityAs(entityB.getEntityBtoEntityAList().stream()
                .map(entityBEntityA -> entityAMap.get(entityBEntityA.getEntityAId()))
                .filter(entityADTO -> entityADTO != null)
                .collect(Collectors.toList()));
        return dto;
    }
}