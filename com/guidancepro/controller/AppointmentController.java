package com.guidancepro.controller;

import com.guidancepro.dao.AppointmentDAO;
import com.guidancepro.dao.StudentDAO;
import com.guidancepro.dao.CounselorDAO;
import com.guidancepro.model.Appointment;
import com.guidancepro.model.Student;
import com.guidancepro.model.Counselor;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Controller for Appointment operations.
 * Handles business logic for appointments.
 */
public class AppointmentController {
    private AppointmentDAO appointmentDAO;
    private StudentDAO studentDAO;
    private CounselorDAO counselorDAO;

    public AppointmentController() {
        appointmentDAO = new AppointmentDAO();
        studentDAO = new StudentDAO();
        counselorDAO = new CounselorDAO();
    }

    public void scheduleAppointment(Student student, Counselor counselor, LocalDateTime dateTime, String notes, boolean reminder) {
        Appointment appointment = new Appointment(0, student, counselor, dateTime, notes, reminder);
        appointmentDAO.addAppointment(appointment);
    }

    public List<Student> getAllStudents() {
        return studentDAO.getAllStudents();
    }

    public List<Counselor> getAllCounselors() {
        return counselorDAO.getAllCounselors();
    }
}
