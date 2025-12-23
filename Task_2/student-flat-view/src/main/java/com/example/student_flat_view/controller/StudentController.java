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

import com.example.student_flat_view.entity.SchoolClass;
import com.example.student_flat_view.entity.StudentInfo;
import com.example.student_flat_view.repository.SchoolClassRepository;
import com.example.student_flat_view.repository.StudentInfoRepository;

@RestController
@RequestMapping("/api/student")
public class StudentController {

    @Autowired
    private StudentInfoRepository studentRepo;

    @Autowired
    private SchoolClassRepository classRepo;

    // Read the version setting from application.properties or application.yml
    @Value("${app.version}")
    private String appVersion;

    // 1. Get All Students (This populates the list)
    @GetMapping("/all")
    public List<StudentInfo> getAllStudents() {
        List<StudentInfo> students = studentRepo.findAll();

        // LOGIC: If Version 1, hide the mobile numbers from the response
        if ("1".equals(appVersion)) {
            for (StudentInfo s : students) {
                s.setMobileNumber(null); // Hide it in the response (does not affect DB)
            }
        }
        return students;
    }

    // 2. Add New Student
    @PostMapping("/add")
    public StudentInfo addStudent(@RequestBody StudentInfo student) {
        // LOGIC: If Version 1, DO NOT save the mobile number
        if ("1".equals(appVersion)) {
            student.setMobileNumber(null);
        }
        return studentRepo.save(student);
    }

    // 3. Delete Student
    @DeleteMapping("/delete")
    public String deleteStudent(@RequestParam Long id) {
        if (studentRepo.existsById(id)) {
            studentRepo.deleteById(id);
            return "Student deleted successfully";
        }
        return "Student not found";
    }

    // 4. Assign Class
    @PostMapping("/assign-class")
    public String assignClass(@RequestParam Long studentId, @RequestParam Long classId) {
        StudentInfo student = studentRepo.findById(studentId).orElse(null);
        SchoolClass schoolClass = classRepo.findById(classId).orElse(null);

        if (student != null && schoolClass != null) {
            student.setSchoolClass(schoolClass);
            studentRepo.save(student);
            return "Class Assigned Successfully!";
        }
        return "Error: Student or Class not found";
    }

    // Extra: API to let the frontend know the current app version
    @GetMapping("/version")
    public String getVersion() {
        return appVersion;
    }
}