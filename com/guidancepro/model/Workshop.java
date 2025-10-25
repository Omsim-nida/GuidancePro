package com.guidancepro.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Model class representing a Workshop or Seminar.
 * Contains details about workshops, including registration.
 */
public class Workshop {
    private int id;
    private String title;
    private LocalDateTime dateTime;
    private String targetAudience;
    private List<Student> registeredStudents;

    public Workshop() {}

    public Workshop(int id, String title, LocalDateTime dateTime, String targetAudience, List<Student> registeredStudents) {
        this.id = id;
        this.title = title;
        this.dateTime = dateTime;
        this.targetAudience = targetAudience;
        this.registeredStudents = registeredStudents;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public String getTargetAudience() { return targetAudience; }
    public void setTargetAudience(String targetAudience) { this.targetAudience = targetAudience; }

    public List<Student> getRegisteredStudents() { return registeredStudents; }
    public void setRegisteredStudents(List<Student> registeredStudents) { this.registeredStudents = registeredStudents; }

    @Override
    public String toString() {
        return title + " on " + dateTime.toString();
    }
}
