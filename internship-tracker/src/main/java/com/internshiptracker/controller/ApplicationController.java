package com.internshiptracker.controller;

import com.internshiptracker.model.Application;
import com.internshiptracker.model.Student;
import com.internshiptracker.model.Internship;
import com.internshiptracker.service.ApplicationService;
import com.internshiptracker.service.StudentService;
import com.internshiptracker.service.InternshipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ApplicationController {

    @Autowired
    private ApplicationService applicationService;

    @Autowired
    private StudentService studentService;

    @Autowired
    private InternshipService internshipService;

    // FIX 1: Make sure this mapping works
    @GetMapping("/applications")
    public String viewApplicationsPage(Model model) {
        System.out.println("=== Loading applications page ===");
        try {
            List<Application> applications = applicationService.getAllApplications();
            System.out.println("Found " + applications.size() + " applications");
            model.addAttribute("listApplications", applications);
            return "applications";
        } catch (Exception e) {
            System.out.println("ERROR in applications: " + e.getMessage());
            e.printStackTrace();
            // Return empty list instead of error
            model.addAttribute("listApplications", List.of());
            return "applications";
        }
    }

    // FIX 2: Simple form handler
    @GetMapping("/showNewApplicationForm")
    public String showNewApplicationForm(Model model) {
        List<Student> students = studentService.getAllStudents();
        List<Internship> internships = internshipService.getAllInternships();

        model.addAttribute("listStudents", students);
        model.addAttribute("listInternships", internships);
        return "add_application";
    }

    // FIX 3: Simple save handler
    @PostMapping("/saveApplication")
    public String saveApplication(@RequestParam Long studentId,
                                  @RequestParam Long internshipId) {
        try {
            Student student = studentService.getStudentById(studentId);
            Internship internship = internshipService.getInternshipById(internshipId);

            Application application = new Application();
            application.setStudent(student);
            application.setInternship(internship);
            application.setResumeLink("");

            applicationService.saveApplication(application);
            return "redirect:/applications";
        } catch (Exception e) {
            e.printStackTrace();
            return "redirect:/applications";
        }
    }

    @GetMapping("/deleteApplication/{id}")
    public String deleteApplication(@PathVariable long id) {
        applicationService.deleteApplication(id);
        return "redirect:/applications";
    }

    @PostMapping("/updateApplicationStatus")
    public String updateApplicationStatus(@RequestParam Long applicationId,
                                          @RequestParam String status) {
        applicationService.updateApplicationStatus(applicationId, status);
        return "redirect:/applications";
    }
}