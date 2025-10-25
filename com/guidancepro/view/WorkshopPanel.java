package com.guidancepro.view;

import com.guidancepro.controller.WorkshopController;
import com.guidancepro.model.Student;
import com.guidancepro.model.Workshop;
import javax.swing.*;
import java.awt.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Panel for organizing workshops/seminars.
 */
public class WorkshopPanel extends JPanel {
    private WorkshopController controller;
    private JTextField titleField;
    private JTextField dateTimeField;
    private JTextField audienceField;
    private JList<Student> studentList;
    private JButton createButton;

    public WorkshopPanel() {
        controller = new WorkshopController();
        setLayout(new GridLayout(5, 2));

        add(new JLabel("Title:"));
        titleField = new JTextField();
        add(titleField);

        add(new JLabel("Date/Time (YYYY-MM-DDTHH:MM):"));
        dateTimeField = new JTextField();
        add(dateTimeField);

        add(new JLabel("Target Audience:"));
        audienceField = new JTextField();
        add(audienceField);

        add(new JLabel("Registered Students:"));
        studentList = new JList<>();
        loadStudents();
        add(new JScrollPane(studentList));

        createButton = new JButton("Create Workshop");
        createButton.addActionListener(e -> createWorkshop());
        add(createButton);
    }

    private void loadStudents() {
        List<Student> students = controller.getAllStudents();
        DefaultListModel<Student> model = new DefaultListModel<>();
        for (Student s : students) {
            model.addElement(s);
        }
        studentList.setModel(model);
    }

    private void createWorkshop() {
        String title = titleField.getText();
        LocalDateTime dateTime = LocalDateTime.parse(dateTimeField.getText());
        String audience = audienceField.getText();
        List<Student> registered = new ArrayList<>();
        for (int i : studentList.getSelectedIndices()) {
            registered.add(studentList.getModel().getElementAt(i));
        }
        controller.createWorkshop(title, dateTime, audience, registered);
        JOptionPane.showMessageDialog(this, "Workshop created!");
    }
}
