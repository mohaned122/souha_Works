package com.elearning.Notification_Service;

import org.springframework.amqp.core.*;
import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.amqp.support.converter.Jackson2JsonMessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitConfig {

    public static final String EXCHANGE_NAME = "platform.events";

    public static final String ADMIN_QUEUE = "admin.queue";
    public static final String STUDENT_QUEUE = "student.queue";
    public static final String COURSE_QUEUE = "book.queue";

    public static final String RK_ADMIN_ALL = "admin.*";     // any admin event
    public static final String RK_STUDENT = "student.*";     // login, enrollment, ...
    public static final String RK_COURSE = "book.*";       // enrollment, dismiss, ...

    @Bean
    public Jackson2JsonMessageConverter jackson2JsonMessageConverter() {
        return new Jackson2JsonMessageConverter();
    }

    @Bean
    public RabbitTemplate rabbitTemplate(ConnectionFactory connectionFactory,
                                         Jackson2JsonMessageConverter messageConverter) {
        RabbitTemplate template = new RabbitTemplate(connectionFactory);
        template.setMessageConverter(messageConverter);
        return template;
    }

    @Bean
    public DirectExchange platformExchange() {
        return new DirectExchange(EXCHANGE_NAME, true, false);
    }

    @Bean
    public Queue adminQueue() {
        return new Queue(ADMIN_QUEUE, true);
    }

    @Bean
    public Queue studentQueue() {
        return new Queue(STUDENT_QUEUE, true);
    }

    @Bean
    public Queue courseQueue() {
        return new Queue(COURSE_QUEUE, true);
    }

    @Bean
    public Binding adminBinding() {
        // all admin events: user created, course created, enrollment created, ...
        return BindingBuilder.bind(adminQueue())
                .to(platformExchange())
                .with("admin.events");
    }

    @Bean
    public Binding studentBinding() {
        // events related to student actions
        return BindingBuilder.bind(studentQueue())
                .to(platformExchange())
                .with("student.events");
    }

    @Bean
    public Binding courseBinding() {
        // events related to course changes
        return BindingBuilder.bind(courseQueue())
                .to(platformExchange())
                .with("course.events");
    }
}
