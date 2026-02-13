<%@ page import="java.util.*,com.expensetracker.dao.ExpenseDAO,com.expensetracker.model.Expense" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Integer userId = (Integer) session.getAttribute("userId");
    if (userId == null) {
        response.sendRedirect("login.jsp");
        return;
    }

    ExpenseDAO expenseDAO = new ExpenseDAO();
    List<Expense> expenses = expenseDAO.getExpensesByUser(userId);

    Map<String, Double> monthlyTotals = expenseDAO.getMonthlyTotals(userId);
    Map<String, Double> yearlyTotals = expenseDAO.getYearlyTotals(userId);
%>
<!DOCTYPE html>
<html>
<head>
    <title>Expense Reports</title>
    <script src="https://cdn.jsdelivr.net/npm/chart.js"></script>
    <script src="https://cdnjs.cloudflare.com/ajax/libs/html2pdf.js/0.10.1/html2pdf.bundle.min.js"></script>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h2 { text-align: center; }
        .chart-container { width: 80%; margin: 20px auto; }
        table { width: 100%; border-collapse: collapse; margin-top: 20px; }
        table, th, td { border: 1px solid #ccc; }
        th, td { padding: 8px; text-align: center; }
        .btn { display: inline-block; margin: 15px auto; padding: 10px 20px;
               background: #007bff; color: white; text-decoration: none; border-radius: 5px; }
        .btn:hover { background: #0056b3; }
    </style>
</head>
<body>

<h2>Expense Reports</h2>
<a href="dashboard.jsp" class="btn">⬅ Back to Dashboard</a>
<a href="#" class="btn" onclick="downloadPDF()">📄 Export PDF</a>

<div id="reportContent">
    <!-- Charts -->
    <div class="chart-container">
        <canvas id="monthlyChart"></canvas>
    </div>
    <div class="chart-container">
        <canvas id="yearlyChart"></canvas>
    </div>

    <!-- Expense Table -->
    <h3>All Expenses</h3>
    <table>
        <thead>
            <tr>
                <th>Date</th>
                <th>Category</th>
                <th>Description</th>
                <th>Amount (₹)</th>
            </tr>
        </thead>
        <tbody>
        <%
            for (Expense e : expenses) {
        %>
            <tr>
                <td><%= e.getDate() %></td>
                <td><%= e.getCategory() %></td>
                <td><%= e.getDescription() %></td>
                <td><%= e.getAmount() %></td>
            </tr>
        <%
            }
        %>
        </tbody>
    </table>
</div>

<script>
    // Chart.js - Monthly Expenses
    const monthlyCtx = document.getElementById('monthlyChart').getContext('2d');
    new Chart(monthlyCtx, {
        type: 'bar',
        data: {
            labels: [<% for(String m: monthlyTotals.keySet()){ %> "<%=m%>", <% } %>],
            datasets: [{
                label: 'Monthly Expenses (₹)',
                data: [<% for(Double v: monthlyTotals.values()){ %> <%=v%>, <% } %>],
                backgroundColor: 'rgba(75, 192, 192, 0.7)'
            }]
        }
    });

    // Chart.js - Yearly Expenses
    const yearlyCtx = document.getElementById('yearlyChart').getContext('2d');
    new Chart(yearlyCtx, {
        type: 'line',
        data: {
            labels: [<% for(String y: yearlyTotals.keySet()){ %> "<%=y%>", <% } %>],
            datasets: [{
                label: 'Yearly Expenses (₹)',
                data: [<% for(Double v: yearlyTotals.values()){ %> <%=v%>, <% } %>],
                borderColor: 'rgba(255, 99, 132, 1)',
                fill: false,
                tension: 0.3
            }]
        }
    });

    // Export PDF with Pagination
    function downloadPDF() {
        const element = document.getElementById('reportContent');
        const opt = {
            margin: 0.5,
            filename: 'Expense_Report.pdf',
            image: { type: 'jpeg', quality: 0.98 },
            html2canvas: { scale: 2 },
            jsPDF: { unit: 'in', format: 'a4', orientation: 'portrait' },
            pagebreak: { mode: ['avoid-all', 'css', 'legacy'] }
        };
        html2pdf().set(opt).from(element).save();
    }
</script>

</body>
</html>