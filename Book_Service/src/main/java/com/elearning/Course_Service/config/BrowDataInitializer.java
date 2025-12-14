package com.elearning.Course_Service.config;

import com.elearning.Course_Service.Entity.Book;
import com.elearning.Course_Service.Entity.Brow;
import com.elearning.Course_Service.Repo.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.LocalDateTime;

@Configuration
public class BrowDataInitializer {

    @Bean
    public CommandLineRunner initBrowData(BookRepo bookRepository,
                                          BrowRepo browRepository) {
        return args -> {
            if (browRepository.count() == 0) {

                // create a sample book if none exists
                Book book = bookRepository.findAll().stream().findFirst()
                        .orElseGet(() -> {
                            Book b = new Book();
                            b.setTitle("Sample Book");
                            b.setDescription("Demo book for brow entity.");
                            b.setAuthor(1L);
                            b.setCreatedAt(LocalDateTime.now());
                            return bookRepository.save(b);
                        });

                Brow brow1 = new Brow();
                brow1.setReason("Student borrow for 7 days");
                brow1.setBook(book);
                brow1.setWho(2L);
                brow1.setBrowedAt(LocalDateTime.now().minusDays(1));

                Brow brow2 = new Brow();
                brow2.setReason("Teacher review copy");
                brow2.setBook(book);
                brow2.setWho(1L);
                brow2.setBrowedAt(LocalDateTime.now());

                browRepository.save(brow1);
                browRepository.save(brow2);
            }
        };
    }
}

