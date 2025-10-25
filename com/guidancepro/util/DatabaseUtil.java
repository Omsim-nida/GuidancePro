package com.guidancepro.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Utility class for database connections.
 * Uses SQLite for local storage.
 */
public class DatabaseUtil {
    private static final String URL = "jdbc:sqlite:guidancepro.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    // Methods to create tables if not exist
    public static void initializeDatabase() {
        // In a real app, execute CREATE TABLE statements here
        // For now, stubbed
        System.out.println("Database initialized (stubbed).");
    }
}
