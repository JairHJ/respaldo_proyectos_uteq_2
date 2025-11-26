package com.example.msb.dto;

import lombok.Data;
import java.util.List;

@Data
public class EntityBDTO {
    private Integer idEntityB;
    private String nombre;
    private List<Integer> entityAIds;
    private List<EntityADTO> entityAs;
}