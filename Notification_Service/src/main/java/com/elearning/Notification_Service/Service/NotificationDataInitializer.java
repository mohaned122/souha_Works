package com.elearning.Notification_Service.Service;


import com.elearning.Notification_Service.NotificationRepository;
import com.elearning.Notification_Service.entity.Notification;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class NotificationDataInitializer {

    @Bean
    CommandLineRunner initNotifications(NotificationRepository notificationRepository) {
        return args -> {
            if (notificationRepository.count() == 0) {
                Notification n1 = new Notification();
                n1.setUserId(1L);
                n1.setMessage("Welcome to the platform!");
                // status & createdAt set by @PrePersist

                Notification n2 = new Notification();
                n2.setUserId(2L);
                n2.setMessage("Your course enrollment has been confirmed.");
                n2.setStatus("SENT");
                n2.setCreatedAt(LocalDateTime.now());

                Notification n3 = new Notification();
                n3.setUserId(1L);
                n3.setMessage("You have a new message from your instructor.");
                // will be PENDING, createdAt set automatically

                notificationRepository.save(n1);
                notificationRepository.save(n2);
                notificationRepository.save(n3);
            }
        };
    }
}
