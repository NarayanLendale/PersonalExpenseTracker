package com.expensetracker.dao;

import com.expensetracker.db.DBConnection;
import com.expensetracker.model.User;

import java.sql.*;

public class UserDAO {

    // 🔹 Register new user
    public boolean register(User user) {
        String sql = "INSERT INTO users (username, password) VALUES (?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword()); // ⚠ Currently plain text

            return ps.executeUpdate() > 0;

        } catch (SQLIntegrityConstraintViolationException e) {
            // Unique constraint violation (username must be unique)
            System.out.println("⚠ Username already exists: " + user.getUsername());
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    // 🔹 Authenticate user (Login)
    public User login(String username, String password) {
        String sql = "SELECT id, username, password FROM users WHERE username=? AND password=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return new User(
                        rs.getInt("id"),
                        rs.getString("username"),
                        rs.getString("password")
                );
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // ❌ Invalid login
    }

    // 🔹 Check if a username already exists
    public boolean userExists(String username) {
        String sql = "SELECT 1 FROM users WHERE username=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, username);
            ResultSet rs = ps.executeQuery();
            return rs.next(); // true if at least one record exists

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
}
