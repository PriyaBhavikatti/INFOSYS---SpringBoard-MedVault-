package com.medvault.controller;

import com.medvault.model.Hospital;
import com.medvault.repository.HospitalRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/hospitals")
public class HospitalController {

    private final HospitalRepository hospitalRepo;

    public HospitalController(HospitalRepository hospitalRepo) {
        this.hospitalRepo = hospitalRepo;
    }

    @GetMapping
    public List<Map<String, Object>> getAll() {
        return hospitalRepo.findAll().stream().map(this::toMap).toList();
    }

    @GetMapping("/{id}")
    public Map<String, Object> getOne(@PathVariable Long id) {
        return hospitalRepo.findById(id).map(this::toMap)
                .orElseThrow(() -> new RuntimeException("Hospital not found"));
    }

    private Map<String, Object> toMap(Hospital h) {
        return Map.of(
                "id", h.getId(),
                "name", h.getName(),
                "type", h.getType() != null ? h.getType() : "",
                "address", h.getAddress() != null ? h.getAddress() : "",
                "rating", h.getRating() != null ? h.getRating() : 0.0,
                "specialists", h.getSpecialists() != null ? h.getSpecialists() : List.of());
    }
}
