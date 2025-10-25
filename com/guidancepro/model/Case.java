package com.guidancepro.model;

import java.time.LocalDate;

/**
 * Model class representing a Student Case.
 * Contains details about a student's case, including notes and follow-up.
 */
public class Case {
    private int id;
    private Student student;
    private String status; // e.g., "Open", "Closed"
    private String notes;
    private LocalDate followUpDate;

    public Case() {}

    public Case(int id, Student student, String status, String notes, LocalDate followUpDate) {
        this.id = id;
        this.student = student;
        this.status = status;
        this.notes = notes;
        this.followUpDate = followUpDate;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public LocalDate getFollowUpDate() { return followUpDate; }
    public void setFollowUpDate(LocalDate followUpDate) { this.followUpDate = followUpDate; }

    @Override
    public String toString() {
        return "Case for " + student.getName() + " - " + status;
    }
}
