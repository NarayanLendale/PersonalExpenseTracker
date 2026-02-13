package com.expensetracker.main;

import com.expensetracker.dao.ExpenseDAO;
import com.expensetracker.dao.UserDAO;
import com.expensetracker.model.Expense;
import com.expensetracker.model.User;
import com.expensetracker.service.ReportService;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class ExpenseTrackerApp {

    private static final Scanner sc = new Scanner(System.in);
    private static final ExpenseDAO expenseDAO = new ExpenseDAO();
    private static final UserDAO userDAO = new UserDAO();
    private static final ReportService reportService = new ReportService();

    public static void main(String[] args) {
        User currentUser = authenticateUser();

        if (currentUser != null) {
            System.out.println("✅ Logged in as: " + currentUser.getUsername());
            showMainMenu(currentUser);
        }

        System.out.println("Goodbye!");
    }

    // 🔹 User Authentication Menu
    private static User authenticateUser() {
        User user = null;

        while (user == null) {
            System.out.println("\n=== Welcome to Personal Expense Tracker ===");
            System.out.println("1. Login");
            System.out.println("2. Register");
            System.out.println("3. Exit");
            System.out.print("Choose option: ");

            String choice = sc.nextLine().trim();

            switch (choice) {
                case "1": // Login
                    System.out.print("Username: ");
                    String username = sc.nextLine().trim();
                    System.out.print("Password: ");
                    String password = sc.nextLine().trim();
                    user = userDAO.login(username, password);

                    if (user == null) {
                        System.out.println("❌ Invalid credentials. Try again.");
                    }
                    break;

                case "2": // Register
                    System.out.print("Choose a username: ");
                    String newUser = sc.nextLine().trim();
                    System.out.print("Choose a password: ");
                    String newPass = sc.nextLine().trim();
                    userDAO.register(new User(0, newUser, newPass));
                    System.out.println("✅ Registration successful! Please login.");
                    break;

                case "3": // Exit
                    return null;

                default:
                    System.out.println("❌ Invalid choice.");
            }
        }

        return user;
    }

    // 🔹 Main Expense Tracker Menu
    private static void showMainMenu(User user) {
        while (true) {
            System.out.println("\n=== Personal Expense Tracker ===");
            System.out.println("1. Add Expense");
            System.out.println("2. View All Expenses");
            System.out.println("3. Category Report (Pie Chart)");
            System.out.println("4. Monthly Report (Bar Chart)");
            System.out.println("5. Yearly Report (Bar Chart)");
            System.out.println("6. Total Expense Summary");
            System.out.println("7. Update Expense");
            System.out.println("8. Delete Expense");
            System.out.println("9. Exit");
            System.out.print("Choose option: ");

            int choice = readInt();

            switch (choice) {
                case 1 -> addExpense(user);
                case 2 -> viewExpenses(user);
                case 3 -> reportService.showCategoryPieChart(expenseDAO.getAllExpenses(user.getId()));
                case 4 -> reportService.showMonthlyBarChart(expenseDAO.getAllExpenses(user.getId()));
                case 5 -> reportService.showYearlyBarChart(expenseDAO.getAllExpenses(user.getId()));
                case 6 -> showTotalSummary(user);
                case 7 -> updateExpense(user);
                case 8 -> deleteExpense(user);
                case 9 -> { return; }
                default -> System.out.println("❌ Invalid choice.");
            }
        }
    }

    // 🔹 Add Expense
    private static void addExpense(User user) {
        System.out.print("Enter category: ");
        String category = sc.nextLine();

        System.out.print("Enter amount: ");
        double amount = readDouble();

        System.out.print("Enter description: ");
        String description = sc.nextLine();

        System.out.print("Enter date (yyyy-mm-dd): ");
        Date date = Date.valueOf(sc.nextLine());

        // ✅ Correct constructor order
        Expense exp = new Expense(0, category, amount, date, description, user.getId());
        expenseDAO.addExpense(exp);

        System.out.println("✅ Expense added successfully!");
    }

    // 🔹 View Expenses
    private static void viewExpenses(User user) {
        List<Expense> expenses = expenseDAO.getAllExpenses(user.getId());
        if (expenses.isEmpty()) {
            System.out.println("No expenses found.");
            return;
        }

        System.out.println("\n--- Expense List ---");
        for (Expense e : expenses) {
            System.out.printf("%d | %s | %.2f | %s | %s%n",
                    e.getId(), e.getCategory(), e.getAmount(), e.getDate(), e.getDescription());
        }
    }

    // 🔹 Show Total Expense Summary
    private static void showTotalSummary(User user) {
        List<Expense> expenses = expenseDAO.getAllExpenses(user.getId());

        double monthlyTotal = expenses.stream()
                .filter(e -> e.getDate().toLocalDate().getMonthValue() == LocalDate.now().getMonthValue()
                        && e.getDate().toLocalDate().getYear() == LocalDate.now().getYear())
                .mapToDouble(Expense::getAmount)
                .sum();

        double yearlyTotal = expenses.stream()
                .filter(e -> e.getDate().toLocalDate().getYear() == LocalDate.now().getYear())
                .mapToDouble(Expense::getAmount)
                .sum();

        double allTimeTotal = expenses.stream()
                .mapToDouble(Expense::getAmount)
                .sum();

        System.out.println("\n=== Total Expense Summary ===");
        System.out.printf("📅 This Month : ₹ %.2f%n", monthlyTotal);
        System.out.printf("📆 This Year  : ₹ %.2f%n", yearlyTotal);
        System.out.printf("🌍 All Time   : ₹ %.2f%n", allTimeTotal);
    }

    // 🔹 Update Expense
    private static void updateExpense(User user) {
        System.out.print("Enter ID of expense to update: ");
        int id = readInt();

        System.out.print("Enter new category: ");
        String category = sc.nextLine();

        System.out.print("Enter new amount: ");
        double amount = readDouble();

        System.out.print("Enter new description: ");
        String description = sc.nextLine();

        System.out.print("Enter new date (yyyy-mm-dd): ");
        Date date = Date.valueOf(sc.nextLine());

        // ✅ Correct constructor order
        Expense updated = new Expense(id, category, amount, date, description, user.getId());
        expenseDAO.updateExpense(updated);

        System.out.println("✅ Expense updated successfully!");
    }

    // 🔹 Delete Expense
    private static void deleteExpense(User user) {
        System.out.print("Enter ID of expense to delete: ");
        int id = readInt();
        expenseDAO.deleteExpense(id, user.getId());
        System.out.println("✅ Expense deleted successfully!");
    }

    // 🔹 Input Helpers
    private static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid number. Try again: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            try {
                return Double.parseDouble(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("❌ Invalid number. Try again: ");
            }
        }
    }
}
