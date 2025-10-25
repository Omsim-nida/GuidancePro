package com.guidancepro.dao;

import com.guidancepro.model.Workshop;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Workshop.
 * Handles CRUD operations for workshops.
 */
public class WorkshopDAO {
    public void addWorkshop(Workshop workshop) {
        // Stubbed
        System.out.println("Added workshop: " + workshop.toString());
    }

    public List<Workshop> getAllWorkshops() {
        // Stubbed
        List<Workshop> workshops = new ArrayList<>();
        // Add sample data if needed
        return workshops;
    }

    public Workshop getWorkshopById(int id) {
        // Stubbed
        return new Workshop(); // Stub
    }

    public void updateWorkshop(Workshop workshop) {
        // Stubbed
        System.out.println("Updated workshop: " + workshop.toString());
    }

    public void deleteWorkshop(int id) {
        // Stubbed
        System.out.println("Deleted workshop with id: " + id);
    }
}
