package com.guidancepro.dao;

import com.guidancepro.model.Student;
import com.guidancepro.util.DatabaseUtil;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Data Access Object for Student.
 * Handles CRUD operations for students.
 */
public class StudentDAO {
    public void addStudent(Student student) {
        // Stubbed: In real app, insert into DB
        System.out.println("Added student: " + student.getName());
    }

    public List<Student> getAllStudents() {
        // Stubbed: In real app, query DB
        List<Student> students = new ArrayList<>();
        students.add(new Student(1, "John Doe", "john@example.com", "123-456-7890", "Good"));
        return students;
    }

    public Student getStudentById(int id) {
        // Stubbed
        return new Student(id, "Stub Student", "stub@example.com", "000-000-0000", "Good");
    }

    public void updateStudent(Student student) {
        // Stubbed
        System.out.println("Updated student: " + student.getName());
    }

    public void deleteStudent(int id) {
        // Stubbed
        System.out.println("Deleted student with id: " + id);
    }
}
