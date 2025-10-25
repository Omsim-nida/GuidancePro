package com.guidancepro.view;

import com.guidancepro.controller.ReportController;
import com.guidancepro.model.Report;
import javax.swing.*;
import java.awt.*;

/**
 * Panel for generating and displaying reports.
 */
public class ReportPanel extends JPanel {
    private ReportController controller;
    private JTextArea reportArea;
    private JButton generateButton;
    private JButton exportButton;

    public ReportPanel() {
        controller = new ReportController();
        setLayout(new BorderLayout());

        reportArea = new JTextArea(10, 50);
        reportArea.setEditable(false);
        add(new JScrollPane(reportArea), BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        generateButton = new JButton("Generate Report");
        generateButton.addActionListener(e -> generateReport());
        buttonPanel.add(generateButton);

        exportButton = new JButton("Export to CSV");
        exportButton.addActionListener(e -> exportReport());
        buttonPanel.add(exportButton);

        add(buttonPanel, BorderLayout.SOUTH);
    }

    private void generateReport() {
        Report report = controller.generateReport();
        reportArea.setText("Total Sessions: " + report.getTotalSessions() + "\n" +
                           "Open Cases: " + report.getOpenCases() + "\n" +
                           "Closed Cases: " + report.getClosedCases() + "\n" +
                           "Upcoming Workshops: " + report.getUpcomingWorkshops());
    }

    private void exportReport() {
        // Stubbed: In real app, export to CSV
        JOptionPane.showMessageDialog(this, "Report exported to CSV (stubbed)!");
    }
}
