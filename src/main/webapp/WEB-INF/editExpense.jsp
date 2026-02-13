<%@ page import="com.expensetracker.dao.ExpenseDAO" %>
<%@ page import="com.expensetracker.model.Expense" %>
<%@ page session="true" %>

<%
    Integer userId = (Integer) session.getAttribute("userId");
    if (userId == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    int expenseId = Integer.parseInt(request.getParameter("id"));
    ExpenseDAO dao = new ExpenseDAO();
    Expense expense = dao.getExpenseById(expenseId, userId);

    if (expense == null) {
        out.println("<h3>Expense not found!</h3>");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
    <title>Edit Expense</title>
</head>
<body>
    <h2>Edit Expense</h2>

    <form action="UpdateExpenseServlet" method="post">
        <input type="hidden" name="id" value="<%= expense.getId() %>">

        <label>Category:</label>
        <input type="text" name="category" value="<%= expense.getCategory() %>" required><br><br>

        <label>Amount:</label>
        <input type="number" step="0.01" name="amount" value="<%= expense.getAmount() %>" required><br><br>

        <label>Date:</label>
        <input type="date" name="date" value="<%= expense.getDate() %>" required><br><br>

        <label>Description:</label>
        <input type="text" name="description" value="<%= expense.getDescription() %>"><br><br>

        <button type="submit">Update Expense</button>
    </form>

    <p><a href="viewExpenses.jsp">⬅ Back to Expenses</a></p>
</body>
</html>
