package com.elearning.Course_Service.config;

import lombok.AllArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class NotificationSender {

    private RabbitTemplate rabbit;

    public void send(String msg){
        rabbit.convertAndSend("notification.queue", msg);
    }
}

