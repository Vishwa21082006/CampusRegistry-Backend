package com.example.student_flat_view.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.student_flat_view.entity.SchoolClass;
import com.example.student_flat_view.repository.SchoolClassRepository;

@RestController
@RequestMapping("/api/class")
public class ClassController {

    @Autowired
    private SchoolClassRepository classRepo;

    // 1. Get All Classes
    @GetMapping("/all")
    public List<SchoolClass> getAllClasses() {
        return classRepo.findAll();
    }

    // 2. Add New Class
    @PostMapping("/add")
    public SchoolClass addClass(@RequestBody SchoolClass schoolClass) {
        return classRepo.save(schoolClass);
    }
}