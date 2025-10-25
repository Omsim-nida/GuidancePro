package com.guidancepro.controller;

import com.guidancepro.dao.WorkshopDAO;
import com.guidancepro.dao.StudentDAO;
import com.guidancepro.model.Workshop;
import com.guidancepro.model.Student;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Controller for Workshop operations.
 * Handles business logic for workshops.
 */
public class WorkshopController {
    private WorkshopDAO workshopDAO;
    private StudentDAO studentDAO;

    public WorkshopController() {
        workshopDAO = new WorkshopDAO();
        studentDAO = new StudentDAO();
    }

    public void createWorkshop(String title, LocalDateTime dateTime, String targetAudience, List<Student> registeredStudents) {
        Workshop workshop = new Workshop(0, title, dateTime, targetAudience, registeredStudents);
        workshopDAO.addWorkshop(workshop);
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }
}
