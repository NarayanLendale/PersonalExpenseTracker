package com.expensetracker.model;

public class User {
    private int id;
    private String username;
    private String password;

    // 🔹 Default constructor
    public User() {}

    // 🔹 Parameterized constructor
    public User(int id, String username, String password) {
        this.id = id;
        this.username = username;
        this.password = password;
    }

    // 🔹 Getters
    public int getId() {
        return id;
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    // 🔹 Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // 🔹 Optional: override toString (useful for debugging/logging)
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                '}';
        // ⚠️ password not included for security
    }
}
