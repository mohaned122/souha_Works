package com.elearning.Notification_Service.Service;


import com.elearning.Notification_Service.NotificationRepository;
import com.elearning.Notification_Service.entity.CreateNotificationRequest;
import com.elearning.Notification_Service.entity.Notification;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificationService {

    private final NotificationRepository repo;

    public NotificationService(NotificationRepository repo) {
        this.repo = repo;
    }

    public List<Notification> getAll() {
        return repo.findAll();
    }

    public Notification create(CreateNotificationRequest req) {
        Notification n = new Notification();
        n.setUserId(req.getUserId()); // user comes from another microservice
        n.setMessage(req.getMessage());
        n.setStatus("SENT");

        return repo.save(n);
    }

    public List<Notification> getByUser(Long userId) {
        return repo.findByUserId(userId);
    }

    public Notification markAsRead(Long id) {
        Notification n = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Notification not found"));

        n.setStatus("SENT");
        n.setReadAt(LocalDateTime.now());
        return repo.save(n);
    }
}

