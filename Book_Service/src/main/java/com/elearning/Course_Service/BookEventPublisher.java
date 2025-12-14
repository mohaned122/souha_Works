package com.elearning.Course_Service;

import com.elearning.Course_Service.Entity.PlatformEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

@Service
public class BookEventPublisher {

    public static final String EXCHANGE_NAME = "platform.events";

    private final RabbitTemplate rabbitTemplate;

    public BookEventPublisher(RabbitTemplate rabbitTemplate) {
        this.rabbitTemplate = rabbitTemplate;
    }


    /**
     * Called when someone leaves/dismisses a course.
     * Notifies the teacher / course owner.
     */
    public void publishNewBorewing(Long courseId, Long brower) {
        PlatformEvent event = new PlatformEvent();
        event.setUserId(brower);          // who receives the notification
        event.setCourseId(courseId);
        event.setType("Brower_DISMISSED");
        event.setMessage("you have new barower.");

        // goes to courseQueue
        rabbitTemplate.convertAndSend(EXCHANGE_NAME, "Book.events", event);
    }
}
