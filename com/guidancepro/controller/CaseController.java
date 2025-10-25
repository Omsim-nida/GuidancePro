package com.guidancepro.controller;

import com.guidancepro.dao.CaseDAO;
import com.guidancepro.dao.StudentDAO;
import com.guidancepro.model.Case;
import com.guidancepro.model.Student;
import java.time.LocalDate;
import java.util.List;

/**
 * Controller for Case operations.
 * Handles business logic for cases.
 */
public class CaseController {
    private CaseDAO caseDAO;
    private StudentDAO studentDAO;

    public CaseController() {
        caseDAO = new CaseDAO();
        studentDAO = new StudentDAO();
    }

    public void addCase(Student student, String status, String notes, LocalDate followUpDate) {
        Case caseObj = new Case(0, student, status, notes, followUpDate);
        caseDAO.addCase(caseObj);
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }
}
