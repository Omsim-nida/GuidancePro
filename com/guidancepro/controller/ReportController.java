package com.guidancepro.controller;

import com.guidancepro.dao.ReportDAO;
import com.guidancepro.model.Report;

/**
 * Controller for Report operations.
 * Handles business logic for reports.
 */
public class ReportController {
    private ReportDAO reportDAO;

    public ReportController() {
        reportDAO = new ReportDAO();
    }

    public Report generateReport() {
        return reportDAO.generateReport();
    }
}
