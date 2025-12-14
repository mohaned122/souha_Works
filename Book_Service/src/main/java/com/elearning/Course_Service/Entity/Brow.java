package com.elearning.Course_Service.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Brow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String reason;
    private int forHowMany = 7;

    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book book;

    private LocalDateTime browedAt = LocalDateTime.now();
    private long who;
}
