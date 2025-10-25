package com.guidancepro.view;

import com.guidancepro.controller.CaseController;
import com.guidancepro.model.Case;
import com.guidancepro.model.Student;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

/**
 * Panel for tracking student cases.
 */
public class CasePanel extends JPanel {
    private CaseController controller;
    private JList<Student> studentList;
    private JTextArea caseNotesArea;
    private JTextField statusField;
    private JTextField followUpField;
    private JButton addCaseButton;

    public CasePanel() {
        controller = new CaseController();
        setLayout(new BorderLayout());

        // Student List
        studentList = new JList<>();
        loadStudents();
        add(new JScrollPane(studentList), BorderLayout.WEST);

        // Case Details
        JPanel detailsPanel = new JPanel(new GridLayout(4, 2));
        detailsPanel.add(new JLabel("Status:"));
        statusField = new JTextField();
        detailsPanel.add(statusField);

        detailsPanel.add(new JLabel("Notes:"));
        caseNotesArea = new JTextArea(5, 20);
        detailsPanel.add(new JScrollPane(caseNotesArea));

        detailsPanel.add(new JLabel("Follow-up Date (YYYY-MM-DD):"));
        followUpField = new JTextField();
        detailsPanel.add(followUpField);

        addCaseButton = new JButton("Add/Update Case");
        addCaseButton.addActionListener(e -> addCase());
        detailsPanel.add(addCaseButton);

        add(detailsPanel, BorderLayout.CENTER);
    }

    private void loadStudents() {
        List<Student> students = controller.getAllStudents();
        DefaultListModel<Student> model = new DefaultListModel<>();
        for (Student s : students) {
            model.addElement(s);
        }
        studentList.setModel(model);
    }

    private void addCase() {
        Student selected = studentList.getSelectedValue();
        if (selected != null) {
            String status = statusField.getText();
            String notes = caseNotesArea.getText();
            LocalDate followUp = LocalDate.parse(followUpField.getText());
            controller.addCase(selected, status, notes, followUp);
            JOptionPane.showMessageDialog(this, "Case added/updated!");
        }
    }
}
