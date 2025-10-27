package com.internshiptracker.controller;

import com.internshiptracker.model.Internship;
import com.internshiptracker.model.Company;
import com.internshiptracker.service.InternshipService;
import com.internshiptracker.service.CompanyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class InternshipController {

    @Autowired
    private InternshipService internshipService;

    @Autowired
    private CompanyService companyService;

    @GetMapping("/")
    public String viewHomePage(Model model) {
        model.addAttribute("listInternships", internshipService.getAllInternships());
        return "index";
    }

    @GetMapping("/internships")
    public String viewInternshipsPage(Model model) {
        model.addAttribute("listInternships", internshipService.getAllInternships());
        return "internships";
    }

    @GetMapping("/showNewInternshipForm")
    public String showNewInternshipForm(Model model) {
        Internship internship = new Internship();
        List<Company> companies = companyService.getAllCompanies();
        model.addAttribute("internship", internship);
        model.addAttribute("listCompanies", companies);
        return "add_internship";
    }

    @PostMapping("/saveInternship")
    public String saveInternship(@ModelAttribute("internship") Internship internship,
                                 @RequestParam("company") Long companyId) {
        try {
            // Get the company from the database
            Company company = companyService.getCompanyById(companyId);
            if (company != null) {
                internship.setCompany(company);
                internshipService.saveInternship(internship);
                return "redirect:/internships";
            } else {
                // Handle case where company is not found
                return "redirect:/showNewInternshipForm?error=Company not found";
            }
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/showNewInternshipForm?error=Error saving internship";
        }
    }

    @GetMapping("/showFormForUpdateInternship/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, Model model) {
        Internship internship = internshipService.getInternshipById(id);
        List<Company> companies = companyService.getAllCompanies();
        model.addAttribute("internship", internship);
        model.addAttribute("listCompanies", companies);
        return "edit_internship";
    }

    @GetMapping("/deleteInternship/{id}")
    public String deleteInternship(@PathVariable(value = "id") long id) {
        internshipService.deleteInternship(id);
        return "redirect:/internships";
    }

    @GetMapping("/internshipDetails/{id}")
    public String viewInternshipDetails(@PathVariable(value = "id") long id, Model model) {
        Internship internship = internshipService.getInternshipById(id);
        model.addAttribute("internship", internship);
        return "internship_details";
    }
}