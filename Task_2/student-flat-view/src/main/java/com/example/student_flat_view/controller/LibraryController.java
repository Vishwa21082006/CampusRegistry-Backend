package com.example.student_flat_view.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_flat_view.entity.BookAllotment;
import com.example.student_flat_view.entity.BookInfo;
import com.example.student_flat_view.entity.StudentInfo;
import com.example.student_flat_view.repository.BookAllotmentRepository;
import com.example.student_flat_view.repository.BookInfoRepository;
import com.example.student_flat_view.repository.StudentInfoRepository;

@RestController
@RequestMapping("/api")
public class LibraryController {

    @Autowired
    private BookInfoRepository bookRepo;

    @Autowired
    private BookAllotmentRepository allotmentRepo;

    @Autowired
    private StudentInfoRepository studentRepo;

    @Value("${app.version}")
    private String appVersion;

    private boolean isVersion1() {
        return "1".equals(appVersion);
    }

    // 1. Get All Books
    @GetMapping("/book/all")
    public Object getAllBooks() {
        if (isVersion1()) {
            return "Library feature is disabled in Version 1";
        }
        return bookRepo.findAll();
    }

    // 2. Add New Book
    @PostMapping("/book/add")
    public Object addBook(@RequestBody BookInfo book) {
        if (isVersion1()) {
            return "Library feature is disabled in Version 1";
        }
        return bookRepo.save(book);
    }

    // 3. Assign Book
    @PostMapping("/library/assign")
    public String assignBook(@RequestParam Long studentId, @RequestParam Long bookId) {
        if (isVersion1()) {
            return "Library feature is disabled in Version 1";
        }

        StudentInfo student = studentRepo.findById(studentId).orElse(null);
        BookInfo book = bookRepo.findById(bookId).orElse(null);

        if (student != null && book != null) {
            BookAllotment allotment = new BookAllotment();
            allotment.setStudent(student);
            allotment.setBook(book);
            allotmentRepo.save(allotment);
            return "Book Assigned Successfully!";
        }
        return "Error: Student or Book not found.";
    }

    // 4. Unassign Book
    @DeleteMapping("/library/unassign")
    public String unassignBook(@RequestParam Long studentId, @RequestParam Long bookId) {
        if (isVersion1()) {
            return "Library feature is disabled in Version 1";
        }

        StudentInfo student = studentRepo.findById(studentId).orElse(null);

        if (student != null) {
            List<BookAllotment> allotments = allotmentRepo.findByStudent(student);

            for (BookAllotment allotment : allotments) {
                if (allotment.getBook() != null && allotment.getBook().getId().equals(bookId)) {
                    allotmentRepo.delete(allotment);
                    return "Book Returned Successfully";
                }
            }
        }
        return "Book allocation not found";
    }

    // 5. Delete Book
    @DeleteMapping("/book/delete")
    public String deleteBook(@RequestParam Long bookId) {
        if (isVersion1()) {
            return "Library feature is disabled in Version 1";
        }

        if (bookRepo.existsById(bookId)) {
            try {
                bookRepo.deleteById(bookId);
                return "Book Deleted Successfully!";
            } catch (Exception e) {
                return "Cannot delete book. It might be assigned to a student.";
            }
        }
        return "Book not found";
    }
}