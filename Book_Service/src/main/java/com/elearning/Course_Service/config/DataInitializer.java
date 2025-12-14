package com.elearning.Course_Service.config;

import com.elearning.Course_Service.Entity.Book;
import com.elearning.Course_Service.Repo.BookRepo;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    public CommandLineRunner initBooks(BookRepo bookRepository) {
        return args -> {
            if (bookRepository.count() == 0) {

                Book b1 = new Book();
                b1.setTitle("Spring Boot Basics");
                b1.setDescription("Introduction to Spring Boot, JPA, and REST APIs.");
                b1.setAuthor(1L);
                b1.setCreatedAt(LocalDateTime.now());

                Book b2 = new Book();
                b2.setTitle("Advanced JPA");
                b2.setDescription("Entity mapping, relationships, and performance tuning.");
                b2.setAuthor(2L);
                b2.setCreatedAt(LocalDateTime.now().minusDays(1));

                bookRepository.saveAll(List.of(b1, b2));
            }
        };
    }
}
