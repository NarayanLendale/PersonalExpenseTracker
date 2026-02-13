package com.expensetracker.servlets;

import com.expensetracker.dao.ExpenseDAO;
import com.expensetracker.model.Expense;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;
import java.util.List;

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private final ExpenseDAO expenseDAO = new ExpenseDAO();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 🔹 Get existing session (don’t create new)
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("userId") == null) {
            // 🔴 Session expired or user not logged in
            response.sendRedirect("login.jsp?message=Session expired. Please log in again.");
            return;
        }

        // ✅ Get logged-in userId
        int userId = (int) session.getAttribute("userId");

        // ✅ Fetch all expenses for this user
        List<Expense> expenses = expenseDAO.getAllExpenses(userId);

        // ✅ Set as request attribute for JSP
        request.setAttribute("expenses", expenses);

        // ✅ Forward to dashboard.jsp
        request.getRequestDispatcher("dashboard.jsp").forward(request, response);
    }
}
