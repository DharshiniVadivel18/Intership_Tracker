package com.internshiptracker.controller;

import com.internshiptracker.model.Company;
import com.internshiptracker.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CompanyController {

    @Autowired
    private CompanyService service;

    @GetMapping("/companies")
    public String viewCompaniesPage(Model model) {
        model.addAttribute("listCompanies", service.getAllCompanies());
        return "companies";
    }

    @GetMapping("/showNewCompanyForm")
    public String showNewCompanyForm(Model model) {
        model.addAttribute("company", new Company());
        return "add_company";
    }

    @PostMapping("/saveCompany")
    public String saveCompany(@ModelAttribute("company") Company company) {
        service.saveCompany(company);
        return "redirect:/companies";
    }

    @GetMapping("/showFormForUpdateCompany/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, Model model) {
        Company company = service.getCompanyById(id);
        model.addAttribute("company", company);
        return "edit_company";
    }

    @GetMapping("/deleteCompany/{id}")
    public String deleteCompany(@PathVariable(value = "id") long id) {
        service.deleteCompany(id);
        return "redirect:/companies";
    }
}