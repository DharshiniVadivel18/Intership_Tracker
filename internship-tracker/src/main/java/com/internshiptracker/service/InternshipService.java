package com.internshiptracker.service;

import com.internshiptracker.model.Internship;
import com.internshiptracker.repository.InternshipRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class InternshipService {

    @Autowired
    private InternshipRepository repository;

    public List<Internship> getAllInternships() {
        return repository.findAll();
    }

    public void saveInternship(Internship internship) {
        repository.save(internship);
    }

    public Internship getInternshipById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteInternship(Long id) {
        repository.deleteById(id);
    }

    public List<Internship> getInternshipsByCompany(Long companyId) {
        return repository.findByCompanyCompanyId(companyId);
    }
}