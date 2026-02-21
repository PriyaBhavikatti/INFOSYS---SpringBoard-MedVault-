package com.medvault.controller;

import com.medvault.dto.AuthRequest;
import com.medvault.dto.AuthResponse;
import com.medvault.dto.RegisterRequest;
import com.medvault.model.Doctor;
import com.medvault.model.Notification;
import com.medvault.model.User;
import com.medvault.repository.DoctorRepository;
import com.medvault.repository.NotificationRepository;
import com.medvault.repository.UserRepository;
import com.medvault.security.JwtUtil;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserRepository userRepo;
    private final DoctorRepository doctorRepo;
    private final NotificationRepository notifRepo;
    private final JwtUtil jwtUtil;
    private final PasswordEncoder passwordEncoder;

    public AuthController(UserRepository userRepo, DoctorRepository doctorRepo,
            NotificationRepository notifRepo, JwtUtil jwtUtil,
            PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.doctorRepo = doctorRepo;
        this.notifRepo = notifRepo;
        this.jwtUtil = jwtUtil;
        this.passwordEncoder = passwordEncoder;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        Optional<User> userOpt = userRepo.findByEmail(req.getEmail());
        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid email or password"));
        }
        User user = userOpt.get();
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            return ResponseEntity.badRequest().body(Map.of("error", "Invalid email or password"));
        }
        Long doctorId = null;
        if (user.getRole() == User.Role.DOCTOR) {
            Optional<Doctor> doc = doctorRepo.findByUserId(user.getId());
            doctorId = doc.map(Doctor::getId).orElse(null);
        }
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        return ResponseEntity.ok(AuthResponse.builder()
                .token(token).role(user.getRole().name())
                .userId(user.getId()).name(user.getName()).email(user.getEmail())
                .doctorId(doctorId).build());
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody RegisterRequest req) {
        if (userRepo.existsByEmail(req.getEmail())) {
            return ResponseEntity.badRequest().body(Map.of("error", "Email already registered"));
        }
        User user = User.builder()
                .name(req.getName()).email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .role(User.Role.PATIENT).phone(req.getPhone()).dob(req.getDob())
                .bloodGroup(req.getBloodGroup()).address(req.getAddress())
                .allergies(req.getAllergies()).conditions(req.getConditions()).build();
        user = userRepo.save(user);
        notifRepo.save(Notification.builder().user(user)
                .title("Welcome to MedVault! \uD83C\uDF89")
                .description("Your account has been created. Start by booking your first appointment.")
                .type("info").read(false).build());
        String token = jwtUtil.generateToken(user.getEmail(), user.getRole().name(), user.getId());
        return ResponseEntity.ok(AuthResponse.builder()
                .token(token).role("PATIENT")
                .userId(user.getId()).name(user.getName()).email(user.getEmail()).build());
    }
}
