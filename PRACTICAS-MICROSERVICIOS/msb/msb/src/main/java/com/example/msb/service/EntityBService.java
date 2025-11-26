package com.example.msb.service;

import com.example.msb.dto.EntityBDTO;
import java.util.List;

public interface EntityBService {
    List<EntityBDTO> getAll();
    EntityBDTO getById(Integer id);
    EntityBDTO create(EntityBDTO entityBDTO);
}