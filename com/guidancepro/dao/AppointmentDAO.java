package com.guidancepro.dao;

import com.guidancepro.model.Appointment;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Appointment.
 * Handles CRUD operations for appointments.
 */
public class AppointmentDAO {
    public void addAppointment(Appointment appointment) {
        // Stubbed
        System.out.println("Added appointment: " + appointment.toString());
    }

    public List<Appointment> getAllAppointments() {
        // Stubbed
        List<Appointment> appointments = new ArrayList<>();
        // Add sample data if needed
        return appointments;
    }

    public Appointment getAppointmentById(int id) {
        // Stubbed
        return new Appointment(); // Stub
    }

    public void updateAppointment(Appointment appointment) {
        // Stubbed
        System.out.println("Updated appointment: " + appointment.toString());
    }

    public void deleteAppointment(int id) {
        // Stubbed
        System.out.println("Deleted appointment with id: " + id);
    }
}
