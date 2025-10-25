package com.guidancepro.view;

import com.guidancepro.controller.AppointmentController;
import com.guidancepro.model.Student;
import com.guidancepro.model.Counselor;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.List;

/**
 * Panel for scheduling appointments.
 */
public class AppointmentPanel extends JPanel {
    private AppointmentController controller;
    private JComboBox<Student> studentCombo;
    private JComboBox<Counselor> counselorCombo;
    private JTextField dateTimeField;
    private JTextArea notesArea;
    private JCheckBox reminderCheck;
    private JButton scheduleButton;

    public AppointmentPanel() {
        controller = new AppointmentController();
        setLayout(new GridLayout(6, 2));

        add(new JLabel("Student:"));
        studentCombo = new JComboBox<>();
        loadStudents();
        add(studentCombo);

        add(new JLabel("Counselor:"));
        counselorCombo = new JComboBox<>();
        loadCounselors();
        add(counselorCombo);

        add(new JLabel("Date/Time (YYYY-MM-DDTHH:MM):"));
        dateTimeField = new JTextField();
        add(dateTimeField);

        add(new JLabel("Notes:"));
        notesArea = new JTextArea(3, 20);
        add(new JScrollPane(notesArea));

        add(new JLabel("Set Reminder:"));
        reminderCheck = new JCheckBox();
        add(reminderCheck);

        scheduleButton = new JButton("Schedule Appointment");
        scheduleButton.addActionListener(e -> scheduleAppointment());
        add(scheduleButton);
    }

    private void loadStudents() {
        List<Student> students = controller.getAllStudents();
        for (Student s : students) {
            studentCombo.addItem(s);
        }
    }

    private void loadCounselors() {
        List<Counselor> counselors = controller.getAllCounselors();
        for (Counselor c : counselors) {
            counselorCombo.addItem(c);
        }
    }

    private void scheduleAppointment() {
        Student student = (Student) studentCombo.getSelectedItem();
        Counselor counselor = (Counselor) counselorCombo.getSelectedItem();
        LocalDateTime dateTime = LocalDateTime.parse(dateTimeField.getText());
        String notes = notesArea.getText();
        boolean reminder = reminderCheck.isSelected();
        controller.scheduleAppointment(student, counselor, dateTime, notes, reminder);
        JOptionPane.showMessageDialog(this, "Appointment scheduled!");
    }
}
