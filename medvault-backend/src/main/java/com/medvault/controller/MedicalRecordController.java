package com.medvault.controller;

import com.medvault.model.MedicalRecord;
import com.medvault.model.User;
import com.medvault.repository.MedicalRecordRepository;
import com.medvault.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/records")
public class MedicalRecordController {

    private final MedicalRecordRepository recordRepo;
    private final UserRepository userRepo;

    public MedicalRecordController(MedicalRecordRepository recordRepo, UserRepository userRepo) {
        this.recordRepo = recordRepo;
        this.userRepo = userRepo;
    }

    private Long getUserId(Authentication auth) {
        return (Long) auth.getDetails();
    }

    @GetMapping
    public List<Map<String, Object>> myRecords(Authentication auth) {
        return recordRepo.findByPatientIdOrderByUploadedAtDesc(getUserId(auth)).stream().map(this::toMap).toList();
    }

    @PostMapping
    public ResponseEntity<?> upload(@RequestBody Map<String, String> body, Authentication auth) {
        User patient = userRepo.findById(getUserId(auth)).orElseThrow();
        String category = body.getOrDefault("category", "Other");
        String icon = switch (category) {
            case "Prescription" -> "\uD83D\uDC8A";
            case "Lab Report" -> "\uD83E\uDDEA";
            case "Diagnosis" -> "\uD83D\uDCCB";
            case "Scan" -> "\uD83D\uDD2C";
            case "Vaccination" -> "\uD83D\uDC89";
            default -> "\uD83D\uDCC4";
        };
        MedicalRecord record = MedicalRecord.builder()
                .patient(patient).name(body.get("name")).category(category)
                .hospital(body.getOrDefault("hospital", "")).doctor(body.getOrDefault("doctor", ""))
                .notes(body.getOrDefault("notes", "")).fileName(body.getOrDefault("fileName", ""))
                .fileSize(body.getOrDefault("fileSize", "")).icon(icon).consentGranted(false).build();
        record = recordRepo.save(record);
        return ResponseEntity.ok(toMap(record));
    }

    @PutMapping("/{id}/consent")
    public ResponseEntity<?> toggleConsent(@PathVariable Long id, @RequestBody Map<String, Boolean> body) {
        return recordRepo.findById(id).map(r -> {
            r.setConsentGranted(body.get("consent"));
            recordRepo.save(r);
            return ResponseEntity.ok(toMap(r));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id, Authentication auth) {
        return recordRepo.findById(id).map(r -> {
            if (!r.getPatient().getId().equals(getUserId(auth))) {
                return ResponseEntity.status(403).<Object>body(Map.of("error", "Forbidden"));
            }
            recordRepo.delete(r);
            return ResponseEntity.ok(Map.of("message", "Record deleted"));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/patient/{patientId}/consented")
    public List<Map<String, Object>> consentedRecords(@PathVariable Long patientId) {
        return recordRepo.findByPatientIdAndConsentGrantedTrue(patientId).stream().map(this::toMap).toList();
    }

    private Map<String, Object> toMap(MedicalRecord r) {
        Map<String, Object> m = new HashMap<>();
        m.put("id", r.getId());
        m.put("patientId", r.getPatient().getId());
        m.put("name", r.getName());
        m.put("category", r.getCategory() != null ? r.getCategory() : "Other");
        m.put("hospital", r.getHospital() != null ? r.getHospital() : "");
        m.put("doctor", r.getDoctor() != null ? r.getDoctor() : "");
        m.put("notes", r.getNotes() != null ? r.getNotes() : "");
        m.put("fileName", r.getFileName() != null ? r.getFileName() : "");
        m.put("fileSize", r.getFileSize() != null ? r.getFileSize() : "");
        m.put("icon", r.getIcon() != null ? r.getIcon() : "\uD83D\uDCC4");
        m.put("consentGranted", r.isConsentGranted());
        m.put("uploadedAt", r.getUploadedAt() != null ? r.getUploadedAt().toString() : "");
        return m;
    }
}
