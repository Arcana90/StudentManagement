package com.example.student_record_management_system;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {
    public static Connection connect() {
        try {
            return DriverManager.getConnection(
                    "jdbc:postgresql://localhost:5432/studentmanagementdata",
                    "postgres",
                    "109330140005"
            );
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}