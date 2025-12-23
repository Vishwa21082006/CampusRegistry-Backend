package com.example.student_flat_view.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.student_flat_view.entity.BookAllotment;
import com.example.student_flat_view.entity.StudentInfo;

public interface BookAllotmentRepository extends JpaRepository<BookAllotment, Long> {
    // UPDATED: Find by the Student Object
    List<BookAllotment> findByStudent(StudentInfo student);
}