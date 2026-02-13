package com.expensetracker.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    // Update these as per your MySQL setup
	private static final String URL = "jdbc:mysql://localhost:3306/ExpenseTrackerDB";
    private static final String USER = "root";  
    private static final String PASSWORD = "@Naru0504";  

    // Method to get DB connection
    public static Connection getConnection() throws SQLException {
        Connection connection = null;
        try {
            // Load MySQL driver
            Class.forName("com.mysql.cj.jdbc.Driver");
            
            // Create connection
            connection = DriverManager.getConnection(URL, USER, PASSWORD);
        } catch (ClassNotFoundException e) {
            System.out.println("MySQL JDBC Driver not found!");
            e.printStackTrace();
        } catch (SQLException e) {
            System.out.println("Database connection failed!");
            e.printStackTrace();
            throw e;
        }
        return connection;
    }
}
