package com.example.student_flat_view.controller;

// UPDATED IMPORTS to match your file names
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_flat_view.entity.StudentInfo;
import com.example.student_flat_view.repository.StudentInfoRepository;

@RestController
@RequestMapping("/api/custom")
public class MasterController {

    @Autowired
    private StudentInfoRepository studentRepo; // Changed from StudentRepository

    @GetMapping("/master-list")
    public List<StudentInfo> getMasterList() { // Changed from Student
        return studentRepo.findAll();
    }
}