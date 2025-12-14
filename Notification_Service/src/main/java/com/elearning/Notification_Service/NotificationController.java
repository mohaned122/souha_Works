package com.elearning.Notification_Service;

import com.elearning.Notification_Service.Service.NotificationService;
import com.elearning.Notification_Service.entity.CreateNotificationRequest;
import com.elearning.Notification_Service.entity.Notification;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/notifications")
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @PostMapping
    public Notification create(@RequestBody CreateNotificationRequest req) {
        return service.create(req);
    }

    @GetMapping("/user/{userId}")
    public List<Notification> getUserNotifications(@PathVariable Long userId){
        return service.getByUser(userId);
    }


    @GetMapping("")
    public List<Notification> getUserNotifications(){
        return service.getAll();
    }

    @PutMapping("/{id}/read")
    public Notification markRead(@PathVariable Long id){
        return service.markAsRead(id);
    }
}

