package com.internshiptracker.service;

import com.internshiptracker.model.Application;
import com.internshiptracker.repository.ApplicationRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository repository;

    public List<Application> getAllApplications() {
        return repository.findAll();
    }

    public void saveApplication(Application application) {
        repository.save(application);
    }

    public Application getApplicationById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteApplication(Long id) {
        repository.deleteById(id);
    }

    public List<Application> getApplicationsByStudent(Long studentId) {
        return repository.findByStudentStudentId(studentId);
    }

    public List<Application> getApplicationsByInternship(Long internshipId) {
        return repository.findByInternshipInternshipId(internshipId);
    }

    public boolean hasStudentApplied(Long studentId, Long internshipId) {
        return repository.existsByStudentStudentIdAndInternshipInternshipId(studentId, internshipId);
    }

    public void updateApplicationStatus(Long applicationId, String status) {
        Application application = repository.findById(applicationId).orElse(null);
        if (application != null) {
            application.setStatus(status);
            repository.save(application);
        }
    }
}