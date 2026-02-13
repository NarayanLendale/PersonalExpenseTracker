package com.expensetracker.model;

import java.sql.Date;

public class Expense {
    private int id;
    private String category;
    private double amount;
    private Date date;
    private String description;
    private int userId;

    // 🔹 Full constructor (for existing expenses)
    public Expense(int id, String category, double amount, Date date, String description, int userId) {
        this.id = id;
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.userId = userId;
    }

    // 🔹 Constructor without ID (for new expenses before saving)
    public Expense(String category, double amount, Date date, String description, int userId) {
        this.category = category;
        this.amount = amount;
        this.date = date;
        this.description = description;
        this.userId = userId;
    }

    // ✅ Getters & Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public Date getDate() { return date; }
    public void setDate(Date date) { this.date = date; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
}
