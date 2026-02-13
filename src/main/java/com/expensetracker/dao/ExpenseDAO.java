package com.expensetracker.dao;

import com.expensetracker.model.Expense;
import com.expensetracker.db.DBConnection;

import java.sql.*;
import java.util.*;

public class ExpenseDAO {

    // ✅ Add new expense
    public boolean addExpense(Expense expense) {
        String sql = "INSERT INTO expenses (category, amount, date, description, user_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, expense.getCategory());
            ps.setDouble(2, expense.getAmount());
            ps.setDate(3, expense.getDate());
            ps.setString(4, expense.getDescription());
            ps.setInt(5, expense.getUserId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ Fetch all expenses for a user
    public List<Expense> getAllExpenses(int userId) {
        List<Expense> list = new ArrayList<>();
        String sql = "SELECT * FROM expenses WHERE user_id=? ORDER BY date DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Expense exp = new Expense(
                        rs.getInt("id"),
                        rs.getString("category"),
                        rs.getDouble("amount"),
                        rs.getDate("date"),
                        rs.getString("description"),
                        rs.getInt("user_id")
                );
                list.add(exp);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ✅ Get a single expense by ID (secured with userId)
    public Expense getExpenseById(int id, int userId) {
        String sql = "SELECT * FROM expenses WHERE id=? AND user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setInt(2, userId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new Expense(
                        rs.getInt("id"),
                        rs.getString("category"),
                        rs.getDouble("amount"),
                        rs.getDate("date"),
                        rs.getString("description"),
                        rs.getInt("user_id")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    // ✅ Update expense
    public boolean updateExpense(Expense expense) {
        String sql = "UPDATE expenses SET category=?, amount=?, date=?, description=? WHERE id=? AND user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, expense.getCategory());
            ps.setDouble(2, expense.getAmount());
            ps.setDate(3, expense.getDate());
            ps.setString(4, expense.getDescription());
            ps.setInt(5, expense.getId());
            ps.setInt(6, expense.getUserId());

            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ Delete expense
    public boolean deleteExpense(int id, int userId) {
        String sql = "DELETE FROM expenses WHERE id=? AND user_id=?";
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.setInt(2, userId);
            return ps.executeUpdate() > 0;

        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }

    // ✅ Fetch expenses (for reports) → same as getAllExpenses but simpler
    public List<Expense> getExpensesByUser(int userId) {
        return getAllExpenses(userId);
    }

    // ✅ Monthly totals (e.g., "January 2025" → 5000.00)
    public Map<String, Double> getMonthlyTotals(int userId) {
        Map<String, Double> monthlyTotals = new LinkedHashMap<>();
        String sql = "SELECT DATE_FORMAT(date, '%M %Y') AS month, SUM(amount) AS total " +
                     "FROM expenses WHERE user_id=? GROUP BY month ORDER BY MIN(date)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                monthlyTotals.put(rs.getString("month"), rs.getDouble("total"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return monthlyTotals;
    }

    // ✅ Yearly totals (e.g., "2025" → 60000.00)
    public Map<String, Double> getYearlyTotals(int userId) {
        Map<String, Double> yearlyTotals = new LinkedHashMap<>();
        String sql = "SELECT YEAR(date) AS year, SUM(amount) AS total " +
                     "FROM expenses WHERE user_id=? GROUP BY year ORDER BY year";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                yearlyTotals.put(String.valueOf(rs.getInt("year")), rs.getDouble("total"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return yearlyTotals;
    }

    // ✅ Category-wise totals (Pie chart support)
    public Map<String, Double> getCategoryTotals(int userId) {
        Map<String, Double> categoryTotals = new LinkedHashMap<>();
        String sql = "SELECT category, SUM(amount) AS total " +
                     "FROM expenses WHERE user_id=? GROUP BY category ORDER BY total DESC";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                categoryTotals.put(rs.getString("category"), rs.getDouble("total"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return categoryTotals;
    }
}
