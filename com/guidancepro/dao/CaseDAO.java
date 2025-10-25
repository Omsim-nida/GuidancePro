package com.guidancepro.dao;

import com.guidancepro.model.Case;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Case.
 * Handles CRUD operations for cases.
 */
public class CaseDAO {
    public void addCase(Case caseObj) {
        // Stubbed
        System.out.println("Added case: " + caseObj.toString());
    }

    public List<Case> getAllCases() {
        // Stubbed
        List<Case> cases = new ArrayList<>();
        // Add sample data if needed
        return cases;
    }

    public Case getCaseById(int id) {
        // Stubbed
        return new Case(); // Stub
    }

    public void updateCase(Case caseObj) {
        // Stubbed
        System.out.println("Updated case: " + caseObj.toString());
    }

    public void deleteCase(int id) {
        // Stubbed
        System.out.println("Deleted case with id: " + id);
    }
}
