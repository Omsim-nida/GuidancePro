package com.guidancepro.model;

import java.time.LocalDateTime;

/**
 * Model class representing an Appointment.
 * Contains details about a counseling session appointment.
 */
public class Appointment {
    private int id;
    private Student student;
    private Counselor counselor;
    private LocalDateTime dateTime;
    private String notes;
    private boolean reminderSet;

    public Appointment() {}

    public Appointment(int id, Student student, Counselor counselor, LocalDateTime dateTime, String notes, boolean reminderSet) {
        this.id = id;
        this.student = student;
        this.counselor = counselor;
        this.dateTime = dateTime;
        this.notes = notes;
        this.reminderSet = reminderSet;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }

    public Counselor getCounselor() { return counselor; }
    public void setCounselor(Counselor counselor) { this.counselor = counselor; }

    public LocalDateTime getDateTime() { return dateTime; }
    public void setDateTime(LocalDateTime dateTime) { this.dateTime = dateTime; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public boolean isReminderSet() { return reminderSet; }
    public void setReminderSet(boolean reminderSet) { this.reminderSet = reminderSet; }

    @Override
    public String toString() {
        return "Appointment with " + counselor.getName() + " on " + dateTime.toString();
    }
}
