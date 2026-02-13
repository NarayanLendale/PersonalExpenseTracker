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
import java.sql.Date;

@WebServlet("/updateExpense")
public class UpdateExpenseServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final ExpenseDAO expenseDAO = new ExpenseDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        HttpSession session = request.getSession();
        Integer userId = (Integer) session.getAttribute("userId");

        if (userId == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        try {
            int id = Integer.parseInt(request.getParameter("id"));
            String category = request.getParameter("category");
            double amount = Double.parseDouble(request.getParameter("amount"));
            Date date = Date.valueOf(request.getParameter("date"));
            String description = request.getParameter("description");

            Expense expense = new Expense(id, category, amount, date, description, userId);
            boolean success = expenseDAO.updateExpense(expense);

            if (success) {
                response.sendRedirect("dashboard.jsp");
            } else {
                request.setAttribute("errorMessage", "Failed to update expense.");
                request.getRequestDispatcher("updateExpense.jsp?id=" + id).forward(request, response);
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error500.jsp");
        }
    }
}
