package com.medvault.controller;

import com.medvault.model.Notification;
import com.medvault.repository.NotificationRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/notifications")
public class NotificationController {

    private final NotificationRepository notifRepo;

    public NotificationController(NotificationRepository notifRepo) {
        this.notifRepo = notifRepo;
    }

    private Long getUserId(Authentication auth) {
        return (Long) auth.getDetails();
    }

    @GetMapping
    public List<Map<String, Object>> getAll(Authentication auth) {
        return notifRepo.findByUserIdOrderByCreatedAtDesc(getUserId(auth)).stream().map(this::toMap).toList();
    }

    @GetMapping("/unread-count")
    public Map<String, Long> unreadCount(Authentication auth) {
        return Map.of("count", notifRepo.countByUserIdAndReadFalse(getUserId(auth)));
    }

    @PutMapping("/{id}/read")
    public ResponseEntity<?> markRead(@PathVariable Long id) {
        return notifRepo.findById(id).map(n -> {
            n.setRead(true);
            notifRepo.save(n);
            return ResponseEntity.ok(toMap(n));
        }).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/read-all")
    public ResponseEntity<?> markAllRead(Authentication auth) {
        List<Notification> notifs = notifRepo.findByUserIdOrderByCreatedAtDesc(getUserId(auth));
        notifs.forEach(n -> n.setRead(true));
        notifRepo.saveAll(notifs);
        return ResponseEntity.ok(Map.of("message", "All notifications marked as read"));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        notifRepo.deleteById(id);
        return ResponseEntity.ok(Map.of("message", "Notification deleted"));
    }

    private Map<String, Object> toMap(Notification n) {
        Map<String, Object> m = new HashMap<>();
        m.put("id", n.getId());
        m.put("title", n.getTitle());
        m.put("description", n.getDescription() != null ? n.getDescription() : "");
        m.put("type", n.getType() != null ? n.getType() : "info");
        m.put("read", n.isRead());
        m.put("createdAt", n.getCreatedAt() != null ? n.getCreatedAt().toString() : "");
        return m;
    }
}
