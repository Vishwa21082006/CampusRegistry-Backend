package com.example.student_flat_view.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "book_allotment")
public class BookAllotment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Link to Student
    @ManyToOne
    @JoinColumn(name = "student_id")
    @JsonIgnore // Prevents infinite loops in JSON
    private StudentInfo student;

    // Link to Book (This allows us to get the Book Name!)
    @ManyToOne
    @JoinColumn(name = "book_id")
    private BookInfo book;

    // --- Getters and Setters ---
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public StudentInfo getStudent() { return student; }
    public void setStudent(StudentInfo student) { this.student = student; }

    public BookInfo getBook() { return book; }
    public void setBook(BookInfo book) { this.book = book; }
}