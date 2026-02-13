package com.expensetracker.service;

import com.expensetracker.db.DBConnection;
import com.expensetracker.model.Expense;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.data.category.DefaultCategoryDataset;
import org.jfree.data.general.DefaultPieDataset;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DateFormatSymbols;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ReportService {

    // ------------------ Pie Chart: Expenses by Category ------------------
    public void showCategoryPieChart(List<Expense> expenses) {
        if (expenses == null || expenses.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No expenses available for Category Report");
            return;
        }

        DefaultPieDataset dataset = new DefaultPieDataset();
        Map<String, Double> categoryTotals = new HashMap<>();

        for (Expense exp : expenses) {
            categoryTotals.put(
                    exp.getCategory(),
                    categoryTotals.getOrDefault(exp.getCategory(), 0.0) + exp.getAmount()
            );
        }

        categoryTotals.forEach(dataset::setValue);

        JFreeChart chart = ChartFactory.createPieChart(
                "Expenses by Category",
                dataset,
                true, true, false
        );

        showChartInFrame("Expense Report - Pie Chart", chart);
    }

    // ------------------ Monthly Report (DB version) ------------------
    public void showMonthlyReport(int year, int month, int userId) {
        String sql = """
                SELECT DAY(date) AS day, SUM(amount) AS total
                FROM expenses
                WHERE user_id = ? AND YEAR(date) = ? AND MONTH(date) = ?
                GROUP BY DAY(date)
                ORDER BY day
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, year);
            ps.setInt(3, month);

            ResultSet rs = ps.executeQuery();
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();

            while (rs.next()) {
                dataset.addValue(
                        rs.getDouble("total"),
                        "Expenses",
                        String.valueOf(rs.getInt("day"))
                );
            }

            JFreeChart barChart = ChartFactory.createBarChart(
                    "Monthly Expense Report - " + new DateFormatSymbols().getMonths()[month - 1] + " " + year,
                    "Day",
                    "Amount",
                    dataset,
                    PlotOrientation.VERTICAL,
                    true, true, false
            );

            showChartInFrame("Monthly Report", barChart);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ------------------ Yearly Report (DB version) ------------------
    public void showYearlyReport(int year, int userId) {
        String sql = """
                SELECT MONTH(date) AS month, SUM(amount) AS total
                FROM expenses
                WHERE user_id = ? AND YEAR(date) = ?
                GROUP BY MONTH(date)
                ORDER BY month
                """;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, year);

            ResultSet rs = ps.executeQuery();
            DefaultCategoryDataset dataset = new DefaultCategoryDataset();

            while (rs.next()) {
                int month = rs.getInt("month");
                String monthName = new DateFormatSymbols().getMonths()[month - 1];
                dataset.addValue(rs.getDouble("total"), "Expenses", monthName);
            }

            JFreeChart barChart = ChartFactory.createBarChart(
                    "Yearly Expense Report - " + year,
                    "Month",
                    "Amount",
                    dataset,
                    PlotOrientation.VERTICAL,
                    true, true, false
            );

            showChartInFrame("Yearly Report", barChart);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ------------------ Wrapper: Monthly chart from List<Expense> ------------------
    public void showMonthlyBarChart(List<Expense> expenses) {
        if (expenses == null || expenses.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No expenses available for Monthly Report");
            return;
        }

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (Expense exp : expenses) {
            String day = String.valueOf(exp.getDate().toLocalDate().getDayOfMonth()); // Assuming java.sql.Date
            dataset.addValue(exp.getAmount(), "Expenses", day);
        }

        JFreeChart barChart = ChartFactory.createBarChart(
                "Monthly Expense Report",
                "Day",
                "Amount",
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false
        );

        showChartInFrame("Monthly Report", barChart);
    }

    // ------------------ Wrapper: Yearly chart from List<Expense> ------------------
    public void showYearlyBarChart(List<Expense> expenses) {
        if (expenses == null || expenses.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No expenses available for Yearly Report");
            return;
        }

        Map<Integer, Double> monthTotals = new HashMap<>();

        for (Expense exp : expenses) {
            int month = exp.getDate().toLocalDate().getMonthValue();
            monthTotals.put(month, monthTotals.getOrDefault(month, 0.0) + exp.getAmount());
        }

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (Map.Entry<Integer, Double> entry : monthTotals.entrySet()) {
            String monthName = new DateFormatSymbols().getMonths()[entry.getKey() - 1];
            dataset.addValue(entry.getValue(), "Expenses", monthName);
        }

        JFreeChart barChart = ChartFactory.createBarChart(
                "Yearly Expense Report",
                "Month",
                "Amount",
                dataset,
                PlotOrientation.VERTICAL,
                true, true, false
        );

        showChartInFrame("Yearly Report", barChart);
    }

    // ------------------ Utility Method ------------------
    private void showChartInFrame(String title, JFreeChart chart) {
        ChartPanel panel = new ChartPanel(chart);
        JFrame frame = new JFrame(title);
        frame.setContentPane(panel);
        frame.setSize(800, 600);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
