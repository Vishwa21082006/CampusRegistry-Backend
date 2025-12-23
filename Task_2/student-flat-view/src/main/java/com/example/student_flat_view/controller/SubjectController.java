package com.example.student_flat_view.controller;

// UPDATED IMPORTS to match your file names
import com.example.student_flat_view.entity.StudentInfo;
import com.example.student_flat_view.entity.SubjectInfo;
import com.example.student_flat_view.repository.StudentInfoRepository;
import com.example.student_flat_view.repository.SubjectInfoRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/subject")
public class SubjectController {

    @Autowired
    private SubjectInfoRepository subjectRepo;

    @Autowired
    private StudentInfoRepository studentRepo; // Changed from StudentRepository

    // 1. Get All Subjects
    @GetMapping("/all")
    public List<SubjectInfo> getAllSubjects() {
        return subjectRepo.findAll();
    }

    // 2. Add New Subject
    @PostMapping("/add")
    public SubjectInfo addSubject(@RequestBody SubjectInfo subject) {
        return subjectRepo.save(subject);
    }

    // 3. Assign Subject to Student
    @PostMapping("/assign")
    public String assignSubject(@RequestParam Long studentId, @RequestParam Long subjectId) {
        // Changed Student to StudentInfo
        StudentInfo student = studentRepo.findById(studentId).orElse(null);
        SubjectInfo subject = subjectRepo.findById(subjectId).orElse(null);

        if (student != null && subject != null) {
            if (!student.getSubjects().contains(subject)) {
                student.getSubjects().add(subject);
                studentRepo.save(student);
                return "Subject Assigned Successfully!";
            }
            return "Student already has this subject.";
        }
        return "Error: Student or Subject not found.";
    }

    // 4. Unassign Subject
    @DeleteMapping("/unassign")
    public String unassignSubject(@RequestParam Long studentId, @RequestParam Long subjectId) {
        // Changed Student to StudentInfo
        StudentInfo student = studentRepo.findById(studentId).orElse(null);
        SubjectInfo subject = subjectRepo.findById(subjectId).orElse(null);

        if (student != null && subject != null) {
            student.getSubjects().remove(subject);
            studentRepo.save(student);
            return "Subject Unassigned Successfully!";
        }
        return "Error unassigning subject.";
    }
}