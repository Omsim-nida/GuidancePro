package com.guidancepro.dao;

import com.guidancepro.model.Report;

/**
 * Data Access Object for Report.
 * Generates reports from data.
 */
public class ReportDAO {
    public Report generateReport() {
        // Stubbed: In real app, query DB for counts
        return new Report(10, 5, 3, 2); // Sample data
    }
}
