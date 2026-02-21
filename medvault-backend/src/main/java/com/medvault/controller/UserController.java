package com.medvault.controller;

import com.medvault.model.User;
import com.medvault.repository.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder;

    public UserController(UserRepository userRepo, PasswordEncoder passwordEncoder) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
    }

    private Long getUserId(Authentication auth) {
        return (Long) auth.getDetails();
    }

    @GetMapping("")
    public ResponseEntity<?> getAllUsers(Authentication auth) {
        // Only admins should call this; security is enforced via WebSecurityConfig if
        // needed
        List<Map<String, Object>> users = userRepo.findAll().stream()
                .map(this::toMap)
                .collect(Collectors.toList());
        return ResponseEntity.ok(users);
    }

    @GetMapping("/me")
    public ResponseEntity<?> getMe(Authentication auth) {
        return userRepo.findById(getUserId(auth)).map(u -> ResponseEntity.ok(toMap(u)))
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/me")
    public ResponseEntity<?> updateMe(Authentication auth, @RequestBody Map<String, String> body) {
        return userRepo.findById(getUserId(auth)).map(user -> {
            if (body.containsKey("name"))
                user.setName(body.get("name"));
            if (body.containsKey("phone"))
                user.setPhone(body.get("phone"));
            if (body.containsKey("dob"))
                user.setDob(body.get("dob"));
            if (body.containsKey("bloodGroup"))
                user.setBloodGroup(body.get("bloodGroup"));
            if (body.containsKey("address"))
                user.setAddress(body.get("address"));
            if (body.containsKey("allergies"))
                user.setAllergies(body.get("allergies"));
            if (body.containsKey("conditions"))
                user.setConditions(body.get("conditions"));
            userRepo.save(user);
            return ResponseEntity.ok(toMap(user));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/me/password")
    public ResponseEntity<?> changePassword(Authentication auth, @RequestBody Map<String, String> body) {
        return userRepo.findById(getUserId(auth)).map(user -> {
            if (!passwordEncoder.matches(body.get("oldPassword"), user.getPassword())) {
                return ResponseEntity.badRequest().<Object>body(Map.of("error", "Current password is incorrect"));
            }
            user.setPassword(passwordEncoder.encode(body.get("newPassword")));
            userRepo.save(user);
            return ResponseEntity.ok(Map.of("message", "Password changed successfully"));
        }).orElse(ResponseEntity.notFound().build());
    }

    private Map<String, Object> toMap(User u) {
        Map<String, Object> m = new HashMap<>();
        m.put("id", u.getId());
        m.put("name", u.getName());
        m.put("email", u.getEmail());
        m.put("role", u.getRole() != null ? u.getRole().name().toLowerCase() : "");
        m.put("phone", u.getPhone() != null ? u.getPhone() : "");
        m.put("dob", u.getDob() != null ? u.getDob() : "");
        m.put("bloodGroup", u.getBloodGroup() != null ? u.getBloodGroup() : "");
        m.put("address", u.getAddress() != null ? u.getAddress() : "");
        m.put("allergies", u.getAllergies() != null ? u.getAllergies() : "");
        m.put("conditions", u.getConditions() != null ? u.getConditions() : "");
        m.put("createdAt", u.getCreatedAt() != null ? u.getCreatedAt().toString() : "");
        return m;
    }
}
