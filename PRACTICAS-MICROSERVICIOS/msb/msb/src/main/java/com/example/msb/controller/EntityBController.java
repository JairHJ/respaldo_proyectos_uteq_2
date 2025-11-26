package com.example.msb.controller;

import com.example.msb.dto.EntityBDTO;
import com.example.msb.service.EntityBService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/api/EntityB")
public class EntityBController {

    @Autowired
    private EntityBService entityBService;

    @GetMapping
    public ResponseEntity<List<EntityBDTO>> getAll() {
        try {
            List<EntityBDTO> entitiesB = entityBService.getAll();
            return ResponseEntity.ok(entitiesB);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(null);
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<EntityBDTO> getById(@PathVariable Integer id) {
        try {
            EntityBDTO dto = entityBService.getById(id);
            return ResponseEntity.ok(dto);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(null);
        }
    }
}