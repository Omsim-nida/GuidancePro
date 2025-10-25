package com.guidancepro.dao;

import com.guidancepro.model.Counselor;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Counselor.
 * Handles CRUD operations for counselors.
 */
public class CounselorDAO {
    public void addCounselor(Counselor counselor) {
        // Stubbed
        System.out.println("Added counselor: " + counselor.getName());
    }

    public List<Counselor> getAllCounselors() {
        // Stubbed
        List<Counselor> counselors = new ArrayList<>();
        counselors.add(new Counselor(1, "Dr. Smith", "Mental Health", "smith@example.com", "987-654-3210"));
        return counselors;
    }

    public Counselor getCounselorById(int id) {
        // Stubbed
        return new Counselor(id, "Stub Counselor", "General", "stub@example.com", "000-000-0000");
    }

    public void updateCounselor(Counselor counselor) {
        // Stubbed
        System.out.println("Updated counselor: " + counselor.getName());
    }

    public void deleteCounselor(int id) {
        // Stubbed
        System.out.println("Deleted counselor with id: " + id);
    }
}
