package com.internshiptracker.repository;

import com.internshiptracker.model.Application;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {
    List<Application> findByStudentStudentId(Long studentId);
    List<Application> findByInternshipInternshipId(Long internshipId);
    boolean existsByStudentStudentIdAndInternshipInternshipId(Long studentId, Long internshipId);
}