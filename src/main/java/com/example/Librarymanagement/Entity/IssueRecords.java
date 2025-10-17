package com.example.Librarymanagement.Entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Entity
@Data
@Table(name ="issurecords")
public class IssueRecords {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate issueDate;
    private LocalDate dueDate;
    private LocalDate returnDate;
    private Boolean isReturned;

    @ManyToOne
    @JoinColumn(name ="useer_id")
    private User user;

    @ManyToOne
    @JoinColumn(name ="book_id")
    private Book book;
}
