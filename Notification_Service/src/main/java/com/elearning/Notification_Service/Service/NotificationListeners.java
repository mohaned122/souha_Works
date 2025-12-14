package com.elearning.Notification_Service.Service;

import com.elearning.Notification_Service.NotificationRepository;
import com.elearning.Notification_Service.RabbitConfig;
import com.elearning.Notification_Service.entity.Notification;
import com.elearning.Notification_Service.entity.PlatformEvent;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
public class NotificationListeners {

    private final NotificationRepository notificationRepository;

    public NotificationListeners(NotificationRepository notificationRepository) {
        this.notificationRepository = notificationRepository;
    }

    @RabbitListener(queues = RabbitConfig.ADMIN_QUEUE)
    public void handleAdminEvent(PlatformEvent event) {
        Notification n = new Notification();
        n.setUserId(event.getUserId());      // or null if global
        n.setMessage("[ADMIN] " + event.getMessage());
        notificationRepository.save(n);
    }

    @RabbitListener(queues = RabbitConfig.STUDENT_QUEUE)
    public void handleStudentEvent(PlatformEvent event) {
        Notification n = new Notification();
        n.setUserId(event.getUserId());
        n.setMessage(event.getMessage());
        notificationRepository.save(n);
    }

    @RabbitListener(queues = RabbitConfig.COURSE_QUEUE)
    public void handleCourseEvent(PlatformEvent event) {
        Notification n = new Notification();
        n.setUserId(event.getUserId());
        n.setMessage(event.getMessage());
        notificationRepository.save(n);
    }
}
