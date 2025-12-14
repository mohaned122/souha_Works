package com.elearning.User_Service;

import com.elearning.User_Service.Entity.DTO.PlatformEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class UserEventPublisher {
    public static final String EXCHANGE_NAME = "platform.events";

    private final RabbitTemplate rabbitTemplate;

    public UserEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }

    public void publishUserCreated(Long userId) {
        PlatformEvent event = new PlatformEvent();

        event.setUserId(userId);
        event.setType("USER_CREATED");
        event.setMessage("Nouvel utilisateur créé (id=" + userId + ").");

        rabbitTemplate.convertAndSend(
                EXCHANGE_NAME, "admin.events", event);
    }

    public void publishLoginSuccess(Long userId) {
        PlatformEvent event = new PlatformEvent();
        event.setUserId(userId);
        event.setType("LOGIN_SUCCESS");
        event.setMessage("Connexion réussie.");

        rabbitTemplate.convertAndSend(
                EXCHANGE_NAME, "student.events", event);
    }
}

