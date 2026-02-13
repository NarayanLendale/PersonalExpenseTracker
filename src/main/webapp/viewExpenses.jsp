<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="java.util.List, com.expensetracker.dao.ExpenseDAO, com.expensetracker.model.Expense" %>
<%
    Integer userId = (Integer) session.getAttribute("userId");
    if (userId == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    ExpenseDAO expenseDAO = new ExpenseDAO();
    List<Expense> expenses = expenseDAO.getAllExpenses(userId);
%>
<!DOCTYPE html>
<html lang="en">
<head>
    <title>View Expenses - Expense Tracker</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(135deg, #a8ec95d1, #e18f90d6);
            min-height: 100vh;
            display: flex;
            justify-content: center;
            align-items: flex-start;
            padding: 40px;
            font-family: "Segoe UI", sans-serif;
        }

        .card {
            background: #fff;
            padding: 25px;
            border-radius: 15px;
            width: 100%;
            max-width: 900px;
            box-shadow: 0px 8px 20px rgba(0, 0, 0, 0.2);
            animation: fadeIn 1s ease-in-out;
        }

        .card h2 {
            text-align: center;
            margin-bottom: 20px;
            font-weight: bold;
            color: #333;
        }

        table {
            margin-top: 15px;
        }

        .btn-action {
            margin: 0 3px;
            font-size: 14px;
            padding: 4px 10px;
            border-radius: 6px;
        }

        .btn-update {
            background: #4CAF50;
            color: #fff;
        }

        .btn-update:hover {
            background: #388e3c;
        }

        .btn-delete {
            background: #f44336;
            color: #fff;
        }

        .btn-delete:hover {
            background: #c62828;
        }

        .back-link {
            display: block;
            text-align: center;
            margin-top: 15px;
            text-decoration: none;
            color: #ff5e62;
            font-weight: 500;
        }

        .back-link:hover {
            text-decoration: underline;
        }

        @keyframes fadeIn {
            from { opacity: 0; transform: translateY(-20px); }
            to   { opacity: 1; transform: translateY(0); }
        }
    </style>
</head>

<body>
    <div class="card">
        <h2>📜 Your Expenses</h2>

        <table class="table table-striped table-hover text-center align-middle">
            <thead class="table-dark">
                <tr>
                    <th>ID</th>
                    <th>Category</th>
                    <th>Amount</th>
                    <th>Date</th>
                    <th>Description</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <%
                    if (expenses != null && !expenses.isEmpty()) {
                        for (Expense e : expenses) {
                %>
                <tr>
                    <td><%= e.getId() %></td>
                    <td><%= e.getCategory() %></td>
                    <td>₹ <%= e.getAmount() %></td>
                    <td><%= e.getDate() %></td>
                    <td><%= e.getDescription() %></td>
                    <td>
                        <a href="updateExpense.jsp?id=<%= e.getId() %>" class="btn btn-update btn-action">✏ Update</a>
                        <a href="deleteExpense?id=<%= e.getId() %>" class="btn btn-delete btn-action"
                           onclick="return confirm('Are you sure you want to delete this expense?');">🗑 Delete</a>
                    </td>
                </tr>
                <%
                        }
                    } else {
                %>
                <tr>
                    <td colspan="6" class="text-muted">No expenses found.</td>
                </tr>
                <% } %>
            </tbody>
        </table>

        <a href="dashboard.jsp" class="back-link">⬅ Back to Dashboard</a>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>