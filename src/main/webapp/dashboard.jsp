<!-- <%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%
    Integer userId = (Integer) session.getAttribute("userId");
    String username = (String) session.getAttribute("username");

    if (userId == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%> -->
<!DOCTYPE html>
<html>

<head>
    <title>Dashboard - Expense Tracker</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background: linear-gradient(145deg, #e0eafc 0%, #cfdef3 100%);
            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
            padding: 20px 0;
        }

        .dashboard-container {
            max-width: 1000px;
            margin: auto;
            padding: 25px;
        }

        h2 {
            color: #486b66;
            font-weight: bold;
            text-align: center;
            margin-bottom: 10px;
        }

        h5 {
            text-align: center;
            margin-bottom: 40px;
            color: #495057;
        }

        .card-grid {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
            gap: 25px;
        }

        .dashboard-card {
            background: rgba(255, 255, 255, 0.92);
            padding: 35px 20px;
            border-radius: 20px;
            box-shadow: 0 10px 25px rgba(0, 0, 0, 0.12);
            text-align: center;
            font-weight: 600;
            font-size: 20px;
            color: #007bff;
            text-decoration: none;
            transition: all 0.4s ease;
            display: flex;
            flex-direction: column;
            justify-content: center;
            align-items: center;
            height: 150px;
            backdrop-filter: blur(3px);
        }

        .dashboard-card span.icon {
            font-size: 42px;
            margin-bottom: 12px;
        }

        .dashboard-card:hover {
            transform: translateY(-10px) scale(1.05);
            box-shadow: 0 16px 35px rgba(197, 2, 2, 0.22);
            background: rgb(234, 227, 227);
        }

        .dashboard-card.logout {
            color: #f87f8b;
        }

        .dashboard-card.logout:hover {
            color: #b02a37;
        }

        /* subtle classic border for all cards */
        .dashboard-card::before {
            content: '';
            position: absolute;
            top: 0;
            left: 0;
            width: 100%;
            height: 100%;
            border-radius: 20px;
            border: 1px solid rgba(0, 0, 0, 0.05);
        }

        footer {
    position: fixed;
    bottom: 0;
    width: 100%;
    color: #495057;
}


    </style>
</head>

<body>
    <div class="dashboard-container">
        <h2>Welcome, <%= username %> 🎉</h2>
        <h5>Your Dashboard</h5>

        <div class="card-grid">
            <a href="addExpense.jsp" class="dashboard-card position-relative">
                <span class="icon">➕</span>
                Add Expense
            </a>
            <a href="viewExpenses.jsp" class="dashboard-card position-relative">
                <span class="icon">📜</span>
                View Expenses
            </a>
            <a href="deleteExpense.jsp" class="dashboard-card position-relative">
                <span class="icon">🗑</span>
                Delete Expense
            </a>
            <a href="reports.jsp" class="dashboard-card position-relative">
                <span class="icon">📊</span>
                View Reports
            </a>
            <a href="logout" class="dashboard-card logout position-relative">
                <span class="icon">🚪</span>
                Logout
            </a>
        </div>
    </div>
<!-- Footer Start -->
<footer class="text-center mt-5 py-4" style="background: #000; color: white;">
    <p style="margin:0;">&copy; 2025 Expense Tracker. All Rights Reserved.</p>
    <p style="margin:0; font-size: 14px;">Designed by YourName | <a href="xyz@gmail.com" style="color: #ffc107; text-decoration: underline;">Contact Us</a></p>
</footer>
<!-- Footer End -->
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
</body>

</html>