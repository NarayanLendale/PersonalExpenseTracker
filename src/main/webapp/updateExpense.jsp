<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.expensetracker.dao.ExpenseDAO, com.expensetracker.model.Expense" %>
<%
    Integer userId = (Integer) session.getAttribute("userId");
    if (userId == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    int id = Integer.parseInt(request.getParameter("id"));
    ExpenseDAO expenseDAO = new ExpenseDAO();
    Expense expense = expenseDAO.getExpenseById(id, userId);
%>
<!DOCTYPE html>
<html>

<head>
    <title>Update Expense</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(135deg, #d4fc79 0%, #96e6a1 100%);
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            height: 100vh;
            display: flex;
            justify-content: center;
            align-items: center;
        }

        .update-container {
            background: #fff;
            padding: 30px;
            border-radius: 15px;
            box-shadow: 0px 8px 20px rgba(0, 0, 0, 0.15);
            width: 450px;
        }

        .update-container h2 {
            text-align: center;
            margin-bottom: 20px;
            font-weight: bold;
            color: #28a745;
        }

        .btn-success {
            width: 100%;
        }

        .back-link {
            text-align: center;
            margin-top: 15px;
        }
    </style>
</head>

<body>
    <div class="update-container">
        <h2>Update Expense</h2>

        <form action="updateExpense" method="post">
            <input type="hidden" name="id" value="<%= expense.getId() %>">

            <div class="mb-3">
                <label for="category" class="form-label">Category:</label>
                <input type="text" class="form-control" id="category" name="category"
                    value="<%= expense.getCategory() %>" required>
            </div>

            <div class="mb-3">
                <label for="amount" class="form-label">Amount:</label>
                <input type="number" step="0.01" class="form-control" id="amount" name="amount"
                    value="<%= expense.getAmount() %>" required>
            </div>

            <div class="mb-3">
                <label for="date" class="form-label">Date:</label>
                <input type="date" class="form-control" id="date" name="date"
                    value="<%= expense.getDate() %>" required>
            </div>

            <div class="mb-3">
                <label for="description" class="form-label">Description:</label>
                <input type="text" class="form-control" id="description" name="description"
                    value="<%= expense.getDescription() %>">
            </div>

            <button type="submit" class="btn btn-success">Update Expense</button>
        </form>

        <p class="back-link"><a href="dashboard.jsp" class="btn btn-link">⬅ Back to Dashboard</a></p>
    </div>

    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>