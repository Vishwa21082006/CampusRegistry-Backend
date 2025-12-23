package com.example.student_flat_view.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository; // <--- MISSING

import com.example.student_flat_view.entity.BookInfo;

@Repository
public interface BookInfoRepository extends JpaRepository<BookInfo, Long> {
}