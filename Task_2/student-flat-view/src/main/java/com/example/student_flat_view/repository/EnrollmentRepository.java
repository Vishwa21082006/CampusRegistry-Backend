package com.example.student_flat_view.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.student_flat_view.entity.Enrollment;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {

    // Find all enrollments for a specific student (used in master list)
    List<Enrollment> findByStudentId(Long studentId);

    // Remove a specific subject assignment for a student (used in unassign)
    void deleteByStudentIdAndSubjectId(Long studentId, Long subjectId);

    // Remove ALL subject assignments when a student is deleted (cascade cleanup)
    void deleteByStudentId(Long studentId);
}