package com.internshiptracker.service;

import com.internshiptracker.model.Company;
import com.internshiptracker.repository.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CompanyService {

    @Autowired
    private CompanyRepository repository;

    public List<Company> getAllCompanies() {
        return repository.findAll();
    }

    public void saveCompany(Company company) {
        repository.save(company);
    }

    public Company getCompanyById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteCompany(Long id) {
        repository.deleteById(id);
    }

    public boolean emailExists(String email) {
        return repository.existsByEmail(email);
    }
}