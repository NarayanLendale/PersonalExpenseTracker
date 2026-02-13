package com.expensetracker.servlets;

import com.expensetracker.dao.UserDAO;
import com.expensetracker.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    private final UserDAO userDAO = new UserDAO();

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String username = request.getParameter("username");
        String password = request.getParameter("password");
       
        // Create User object
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        

        boolean success = userDAO.register(user);

        if (success) {
            // ✅ Registration successful → go to login
            request.setAttribute("successMessage", "Registration successful! Please log in.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            // ❌ Failed
            request.setAttribute("errorMessage", "Username or Email already exists.");
            request.getRequestDispatcher("register.jsp").forward(request, response);
        }
    }
}
