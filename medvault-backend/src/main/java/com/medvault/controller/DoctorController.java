package com.medvault.controller;

import com.medvault.model.Doctor;
import com.medvault.repository.DoctorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController {

    private final DoctorRepository doctorRepo;

    public DoctorController(DoctorRepository doctorRepo) {
        this.doctorRepo = doctorRepo;
    }

    @GetMapping
    public List<Map<String, Object>> getAll(@RequestParam(required = false) Long hospitalId) {
        List<Doctor> docs = hospitalId != null
                ? doctorRepo.findByHospitalId(hospitalId)
                : doctorRepo.findAll();
        return docs.stream().map(this::toMap).toList();
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getOne(@PathVariable Long id) {
        return doctorRepo.findById(id).map(d -> ResponseEntity.ok(toMap(d)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMyProfile(Authentication auth) {
        Long userId = (Long) auth.getDetails();
        return doctorRepo.findByUserId(userId).map(d -> ResponseEntity.ok(toMap(d)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/me")
    public ResponseEntity<?> updateMyProfile(Authentication auth, @RequestBody Map<String, String> body) {
        Long userId = (Long) auth.getDetails();
        return doctorRepo.findByUserId(userId).map(doc -> {
            if (body.containsKey("phone"))
                doc.setPhone(body.get("phone"));
            if (body.containsKey("bio"))
                doc.setBio(body.get("bio"));
            if (body.containsKey("availability"))
                doc.setAvailability(body.get("availability"));
            if (body.containsKey("experience"))
                doc.setExperience(body.get("experience"));
            doctorRepo.save(doc);
            return ResponseEntity.ok(toMap(doc));
        }).orElse(ResponseEntity.notFound().build());
    }

    private Map<String, Object> toMap(Doctor d) {
        Map<String, Object> m = new HashMap<>();
        m.put("id", d.getId());
        m.put("name", d.getName());
        m.put("specialty", d.getSpecialty() != null ? d.getSpecialty() : "");
        m.put("experience", d.getExperience() != null ? d.getExperience() : "");
        m.put("bio", d.getBio() != null ? d.getBio() : "");
        m.put("availability", d.getAvailability() != null ? d.getAvailability() : "");
        m.put("phone", d.getPhone() != null ? d.getPhone() : "");
        m.put("email", d.getEmail() != null ? d.getEmail() : "");
        m.put("initial", d.getInitial() != null ? d.getInitial() : "");
        m.put("services", d.getServices() != null ? d.getServices() : List.of());
        if (d.getHospital() != null) {
            m.put("hospitalId", d.getHospital().getId());
            m.put("hospitalName", d.getHospital().getName());
        }
        return m;
    }
}
