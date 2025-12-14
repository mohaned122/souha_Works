package com.elearning.Course_Service.service;

import com.elearning.Course_Service.Entity.*;
import com.elearning.Course_Service.Repo.*;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class BrowService {

    private final BrowRepo browRepository;
    private final BookRepo bookRepository;
    private final UserClient userClient;

    public BrowService(BrowRepo browRepository,
                       BookRepo bookRepository,
                       UserClient userClient) {
        this.browRepository = browRepository;
        this.bookRepository = bookRepository;
        this.userClient = userClient;
    }

    public Brow createBrow(Long bookId, String token, String reason, int forHowManyDays) {
        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        Long userId = userClient.resolveUserIdFromToken(token); // call user microservice

        Brow brow = new Brow();
        brow.setBook(book);
        brow.setReason(reason);
        brow.setForHowMany(forHowManyDays);
        brow.setWho(userId);              // now comes from user microservice
        brow.setBrowedAt(LocalDateTime.now());

        return browRepository.save(brow);
    }
}

