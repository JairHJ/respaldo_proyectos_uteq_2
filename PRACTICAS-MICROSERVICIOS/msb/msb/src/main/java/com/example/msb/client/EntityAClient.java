package com.example.msb.client;

import java.util.List;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.msb.dto.EntityADTO;

@FeignClient(name = "msa")
public interface EntityAClient {

    @PostMapping("/api/entitya/by-ids")
    List<EntityADTO> getEntityAByIds(@RequestBody List<Integer> ids);
}