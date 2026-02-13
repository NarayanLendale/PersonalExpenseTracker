package com.expensetracker.servlets;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // 🔹 Get existing session (do not create a new one)
        HttpSession session = request.getSession(false);

        if (session != null) {
            // ✅ Invalidate session → remove all attributes (userId, username, etc.)
            session.invalidate();
        }

        // 🔹 Redirect to login page with logout success message
        response.sendRedirect("login.jsp?message=You have logged out successfully.");
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Allow logout via POST requests too
        doGet(request, response);
    }
}
