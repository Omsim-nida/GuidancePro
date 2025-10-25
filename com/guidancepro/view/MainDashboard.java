package com.guidancepro.view;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

/**
 * Main Dashboard View.
 * Contains menus and panels for different functionalities.
 */
public class MainDashboard extends JFrame {
    private JPanel mainPanel;
    private AppointmentPanel appointmentPanel;
    private CasePanel casePanel;
    private WorkshopPanel workshopPanel;
    private ReportPanel reportPanel;

    public MainDashboard() {
        setTitle("GuidancePro: Smart Guidance Office Management System");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Menu Bar
        JMenuBar menuBar = new JMenuBar();
        JMenu menu = new JMenu("Modules");
        JMenuItem appointmentsItem = new JMenuItem("Counseling Sessions");
        JMenuItem casesItem = new JMenuItem("Student Cases");
        JMenuItem workshopsItem = new JMenuItem("Workshops & Programs");
        JMenuItem reportsItem = new JMenuItem("Reports");

        menu.add(appointmentsItem);
        menu.add(casesItem);
        menu.add(workshopsItem);
        menu.add(reportsItem);
        menuBar.add(menu);
        setJMenuBar(menuBar);

        // Panels
        mainPanel = new JPanel(new CardLayout());
        appointmentPanel = new AppointmentPanel();
        casePanel = new CasePanel();
        workshopPanel = new WorkshopPanel();
        reportPanel = new ReportPanel();

        mainPanel.add(appointmentPanel, "Appointments");
        mainPanel.add(casePanel, "Cases");
        mainPanel.add(workshopPanel, "Workshops");
        mainPanel.add(reportPanel, "Reports");

        add(mainPanel, BorderLayout.CENTER);

        // Menu Listeners
        appointmentsItem.addActionListener(e -> showPanel("Appointments"));
        casesItem.addActionListener(e -> showPanel("Cases"));
        workshopsItem.addActionListener(e -> showPanel("Workshops"));
        reportsItem.addActionListener(e -> showPanel("Reports"));
    }

    private void showPanel(String name) {
        CardLayout cl = (CardLayout) mainPanel.getLayout();
        cl.show(mainPanel, name);
    }
}
