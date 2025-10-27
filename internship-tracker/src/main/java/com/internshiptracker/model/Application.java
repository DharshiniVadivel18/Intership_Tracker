package com.internshiptracker.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "applications")
public class Application {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long applicationId;

    @ManyToOne
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne
    @JoinColumn(name = "internship_id", nullable = false)
    private Internship internship;

    @Column(name = "applied_on")
    private LocalDateTime appliedOn;

    @Column(length = 20)
    private String status;

    @Column(name = "resume_link", length = 255)
    private String resumeLink;

    @Column(columnDefinition = "TEXT")
    private String notes;

    // Constructors
    public Application() {
        this.appliedOn = LocalDateTime.now();
        this.status = "Pending";
    }

    public Application(Student student, Internship internship, String resumeLink) {
        this();
        this.student = student;
        this.internship = internship;
        this.resumeLink = resumeLink;
    }

    // Getters and Setters
    public Long getApplicationId() { return applicationId; }
    public void setApplicationId(Long applicationId) { this.applicationId = applicationId; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Internship getInternship() { return internship; }
    public void setInternship(Internship internship) { this.internship = internship; }

    public LocalDateTime getAppliedOn() { return appliedOn; }
    public void setAppliedOn(LocalDateTime appliedOn) { this.appliedOn = appliedOn; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getResumeLink() { return resumeLink; }
    public void setResumeLink(String resumeLink) { this.resumeLink = resumeLink; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
}