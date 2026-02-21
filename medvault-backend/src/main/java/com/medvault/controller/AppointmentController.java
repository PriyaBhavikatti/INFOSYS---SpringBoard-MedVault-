package com.medvault.controller;

import com.medvault.model.*;
import com.medvault.repository.*;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController {

    private final AppointmentRepository aptRepo;
    private final DoctorRepository doctorRepo;
    private final UserRepository userRepo;
    private final NotificationRepository notifRepo;

    public AppointmentController(AppointmentRepository aptRepo, DoctorRepository doctorRepo,
            UserRepository userRepo, NotificationRepository notifRepo) {
        this.aptRepo = aptRepo;
        this.doctorRepo = doctorRepo;
        this.userRepo = userRepo;
        this.notifRepo = notifRepo;
    }

    private Long getUserId(Authentication auth) {
        return (Long) auth.getDetails();
    }

    @PostMapping
    public ResponseEntity<?> book(@RequestBody Map<String, Object> body, Authentication auth) {
        Long patientId = getUserId(auth);
        Long doctorId = Long.parseLong(body.get("doctorId").toString());
        User patient = userRepo.findById(patientId).orElseThrow();
        Doctor doctor = doctorRepo.findById(doctorId).orElseThrow();

        Appointment apt = Appointment.builder()
                .patient(patient).doctor(doctor)
                .date((String) body.get("date")).time((String) body.get("time"))
                .reason((String) body.get("reason")).status(Appointment.Status.PENDING).build();
        apt = aptRepo.save(apt);

        if (doctor.getUser() != null) {
            notifRepo.save(Notification.builder().user(doctor.getUser())
                    .title("New Appointment Request")
                    .description(patient.getName() + " has requested an appointment on " + apt.getDate() + " at "
                            + apt.getTime())
                    .type("appointment").read(false).build());
        }
        return ResponseEntity.ok(toMap(apt));
    }

    @GetMapping("/my")
    public List<Map<String, Object>> myAppointments(Authentication auth) {
        return aptRepo.findByPatientIdOrderByCreatedAtDesc(getUserId(auth)).stream().map(this::toMap).toList();
    }

    @GetMapping("/doctor")
    public ResponseEntity<?> doctorAppointments(Authentication auth) {
        Long userId = getUserId(auth);
        return doctorRepo.findByUserId(userId)
                .map(doc -> ResponseEntity
                        .ok(aptRepo.findByDoctorIdOrderByCreatedAtDesc(doc.getId()).stream().map(this::toMap).toList()))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/doctor/today")
    public ResponseEntity<?> todaySchedule(Authentication auth) {
        Long userId = getUserId(auth);
        String today = java.time.LocalDate.now().toString();
        return doctorRepo
                .findByUserId(userId).map(doc -> ResponseEntity.ok(aptRepo
                        .findByDoctorIdAndDateOrderByTime(doc.getId(), today).stream().map(this::toMap).toList()))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(@PathVariable Long id, @RequestBody Map<String, String> body,
            Authentication auth) {
        return aptRepo.findById(id).map(apt -> {
            String statusStr = body.get("status").toUpperCase();
            apt.setStatus(Appointment.Status.valueOf(statusStr));
            aptRepo.save(apt);
            String msg = switch (apt.getStatus()) {
                case ACCEPTED -> "Your appointment with " + apt.getDoctor().getName() + " on " + apt.getDate()
                        + " has been accepted \u2705";
                case DECLINED ->
                    "Your appointment with " + apt.getDoctor().getName() + " on " + apt.getDate() + " was declined.";
                case COMPLETED -> "Your appointment with " + apt.getDoctor().getName() + " is marked as completed.";
                default -> "";
            };
            if (!msg.isEmpty()) {
                notifRepo.save(Notification.builder().user(apt.getPatient())
                        .title("Appointment " + capitalize(statusStr)).description(msg)
                        .type("appointment").read(false).build());
            }
            return ResponseEntity.ok(toMap(apt));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> cancel(@PathVariable Long id, Authentication auth) {
        return aptRepo.findById(id).map(apt -> {
            if (!apt.getPatient().getId().equals(getUserId(auth))) {
                return ResponseEntity.status(403).<Object>body(Map.of("error", "Forbidden"));
            }
            aptRepo.delete(apt);
            return ResponseEntity.ok(Map.of("message", "Appointment cancelled"));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}/feedback")
    public ResponseEntity<?> feedback(@PathVariable Long id, @RequestBody Map<String, Object> body) {
        return aptRepo.findById(id).map(apt -> {
            apt.setFeedbackRating(Integer.parseInt(body.get("rating").toString()));
            apt.setFeedbackComment((String) body.get("comment"));
            aptRepo.save(apt);
            return ResponseEntity.ok(toMap(apt));
        }).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/all")
    public List<Map<String, Object>> allAppointments() {
        return aptRepo.findAll().stream()
                .sorted(Comparator.comparing(Appointment::getCreatedAt,
                        Comparator.nullsLast(Comparator.reverseOrder())))
                .map(this::toMap).toList();
    }

    private Map<String, Object> toMap(Appointment a) {
        Map<String, Object> m = new HashMap<>();
        m.put("id", a.getId());
        m.put("patientId", a.getPatient().getId());
        m.put("patientName", a.getPatient().getName());
        m.put("patientEmail", a.getPatient().getEmail());
        m.put("patientPhone", a.getPatient().getPhone() != null ? a.getPatient().getPhone() : "");
        m.put("doctorId", a.getDoctor().getId());
        m.put("doctorName", a.getDoctor().getName());
        m.put("doctorSpecialty", a.getDoctor().getSpecialty() != null ? a.getDoctor().getSpecialty() : "");
        m.put("hospitalName", a.getDoctor().getHospital() != null ? a.getDoctor().getHospital().getName() : "");
        m.put("date", a.getDate() != null ? a.getDate() : "");
        m.put("time", a.getTime() != null ? a.getTime() : "");
        m.put("reason", a.getReason() != null ? a.getReason() : "");
        m.put("status", a.getStatus().name().toLowerCase());
        m.put("feedbackRating", a.getFeedbackRating());
        m.put("feedbackComment", a.getFeedbackComment() != null ? a.getFeedbackComment() : "");
        m.put("createdAt", a.getCreatedAt() != null ? a.getCreatedAt().toString() : "");
        return m;
    }

    private String capitalize(String s) {
        if (s == null || s.isEmpty())
            return s;
        return Character.toUpperCase(s.charAt(0)) + s.substring(1).toLowerCase();
    }
}
