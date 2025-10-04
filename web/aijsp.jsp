<%@ page import="java.sql.*" %>
<%@ page import="db.DB" %>
<%
    // ---- Retrieve query parameters ----
    String age  = request.getParameter("age");
    String bmi  = request.getParameter("bmi");
    String goal = request.getParameter("goal");

    String sql = "SELECT Workout, Meal, Mindfulness FROM fitness WHERE Age > ? AND BMI > ? AND FitnessGoal = ? ORDER BY Age ASC, BMI ASC";

    Connection cn = null;
    PreparedStatement ps = null;
    ResultSet rs = null;
    boolean hasData = false;
%>
<!DOCTYPE html>
<html lang="en">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Fitness Recommendations</title>
<style>
    body {
        font-family: "Segoe UI", Arial, sans-serif;
        background: #f0f4f8;
        margin: 0;
        padding: 30px;
       font-family: 'Arial', sans-serif;
            background-color: #f0f4f8;
            color: #333;
            background-repeat: no-repeat;
            background-size: cover;
            background-attachment: fixed;
            backdrop-filter: blur(1px);
            background-image: url(https://img.freepik.com/premium-photo/woman-practice-yoga-template-white-green-namaste-copy-space_759575-11182.jpg?w=1480);
    }
    h1 {
        text-align: center;
        color: #222;
        margin-bottom: 24px;
    }
    table {
        width: 90%;
        max-width: 900px;
        margin: 0 auto;
        border-collapse: collapse;
        background: #fff;
        box-shadow: 0 4px 18px rgba(0,0,0,0.08);
    }
    th, td {
        padding: 14px 18px;
        border-bottom: 1px solid #ddd;
        text-align: left;
    }
    th {
        background: #3b82f6;
        color: #fff;
        font-size: 16px;
        letter-spacing: 0.3px;
    }
    tr:nth-child(even) { background: #f9fafb; }
    tr:hover { background: #e0f2fe; }
    .no-data {
        text-align: center;
        margin-top: 40px;
        color: #555;
        font-size: 18px;
    }
</style>
</head>
<body>
<h1>Your Fitness Plan</h1>

<%
    try {
        cn = DB.connection();
        ps = cn.prepareStatement(sql);
        ps.setString(1, age);
        ps.setString(2, bmi);
        ps.setString(3, goal);
        rs = ps.executeQuery();
%>

<table>
    <tr>
        <th>Workout</th>
        <th>Meal</th>
        <th>Mindfulness</th>
    </tr>

<%
        while (rs.next()) {
            hasData = true;
%>
    <tr>
  <td><%= rs.getString("Workout")
             .replaceAll("\\s*;\\s*", "<br>") %></td>

  <td><%= rs.getString("Meal")
             .replaceAll("\\s*;\\s*", "<br>") %></td>

  <td><%= rs.getString("Mindfulness")
             .replaceAll("\\s*;\\s*", "<br>") %></td>
</tr>

<%
        } // end while
%>
</table>

<%
        if (!hasData) {
%>
    <p class="no-data">No records found for the given criteria.</p>
<%
        }
    } catch (Exception e) {
%>
    <p class="no-data">Error: <%= e.getMessage() %></p>
<%
    } 
%>

</body>
</html>
