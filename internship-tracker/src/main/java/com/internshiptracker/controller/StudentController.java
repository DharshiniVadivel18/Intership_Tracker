package com.internshiptracker.controller;

import com.internshiptracker.model.Student;
import com.internshiptracker.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService service;

    @GetMapping("/students")
    public String viewStudentsPage(Model model) {
        model.addAttribute("listStudents", service.getAllStudents());
        return "students";
    }

    @GetMapping("/showNewStudentForm")
    public String showNewStudentForm(Model model) {
        model.addAttribute("student", new Student());
        return "add_student";
    }

    @PostMapping("/saveStudent")
    public String saveStudent(@ModelAttribute("student") Student student) {
        service.saveStudent(student);
        return "redirect:/students";
    }

    @GetMapping("/showFormForUpdateStudent/{id}")
    public String showFormForUpdate(@PathVariable(value = "id") long id, Model model) {
        Student student = service.getStudentById(id);
        model.addAttribute("student", student);
        return "edit_student";
    }

    @GetMapping("/deleteStudent/{id}")
    public String deleteStudent(@PathVariable(value = "id") long id) {
        service.deleteStudent(id);
        return "redirect:/students";
    }
}