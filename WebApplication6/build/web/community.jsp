<%@ page import="java.sql.*,db.DB" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1.0">
  <title>Fitness Members & Expert Network</title>
  <style>
    body {
      font-family: "Segoe UI", Arial, sans-serif;
      margin: 0;
      background: url("https://img.freepik.com/premium-photo/woman-practice-yoga-template-white-green-namaste-copy-space_759575-11182.jpg?w=1480") no-repeat center center/cover;
      color: #222;
      display: flex;
      justify-content: center;
      padding: 40px 15px;
    }
    .container {
      width: 100%;
      max-width: 750px;
      background: rgba(255, 255, 255, 0.7);
      backdrop-filter: blur(8px);
      border-radius: 18px;
      padding: 25px 30px;
      box-shadow: 0 8px 30px rgba(0, 0, 0, 0.15);
    }
    h2 {
      text-align: center;
      margin: 25px 0 15px;
      font-size: 22px;
      color: #2563eb;
      letter-spacing: 0.5px;
    }

    /* Members List */
    .list { display: flex; flex-direction: column; gap: 15px; }
    .card {
      display: flex;
      align-items: center;
      background: rgba(255, 255, 255, 0.85);
      border-radius: 12px;
      padding: 14px 18px;
      transition: 0.3s;
    }
    .card:hover {
      transform: translateY(-3px);
      box-shadow: 0 8px 20px rgba(0, 0, 0, 0.12);
      background: rgba(255, 255, 255, 0.95);
    }
    .avatar {
      width: 48px;
      height: 48px;
      border-radius: 50%;
      background: linear-gradient(135deg, #34d399, #2563eb);
      color: white;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 18px;
      font-weight: bold;
      margin-right: 15px;
      flex-shrink: 0;
    }
    .info { display: flex; flex-direction: column; }
    .username { font-weight: 600; font-size: 15px; }
    .handle { font-size: 13px; color: #666; }

    /* Expert Network */
    .experts {
      display: flex;
      flex-direction: column;
      gap: 15px;
      margin-top: 20px;
    }
    .expert-card {
      display: flex;
      align-items: center;
      justify-content: space-between;
      background: rgba(255, 255, 255, 0.85);
      padding: 15px 20px;
      border-radius: 14px;
      box-shadow: 0 5px 15px rgba(0,0,0,0.08);
      transition: 0.3s;
    }
    .expert-card:hover {
      transform: translateY(-4px);
      background: rgba(255,255,255,0.95);
    }
    .expert-avatar {
      width: 50px;
      height: 50px;
      border-radius: 50%;
      background: linear-gradient(135deg,#2563eb,#34d399);
      color: white;
      font-size: 20px;
      font-weight: bold;
      display: flex;
      align-items: center;
      justify-content: center;
      margin-right: 15px;
      flex-shrink: 0;
    }
    .expert-info {
      flex: 1;
      display: flex;
      flex-direction: column;
    }
    .expert-name {
      font-weight: 600;
      font-size: 16px;
    }
    .expert-handle {
      font-size: 13px;
      color: #666;
    }
    .expert-role {
      font-size: 13px;
      font-style: italic;
      color: #2563eb;
    }
    .expert-rating {
      font-size: 14px;
      color: #f59e0b;
      margin-top: 4px;
    }
    .connect-btn {
      background: #2563eb;
      color: white;
      border: none;
      padding: 7px 14px;
      border-radius: 8px;
      cursor: pointer;
      font-size: 13px;
      transition: 0.3s;
    }
    .connect-btn:hover {
      background: #1d4ed8;
    }
  </style>
</head>
<body>
<div class="container">

  <!-- Fitness Members -->
  <h2>Fitness Members</h2>
  <div class="list">
    <%
      Statement st=DB.statement();
      String s="Select name,emailid,age,gender from info";
      try{
          ResultSet rs=st.executeQuery(s);
          while(rs.next()) { 
            String name=rs.getString("name");
            String age=rs.getString("age");
            String email=rs.getString("emailid");
            String gender=rs.getString("gender");
            String avatar = (name != null && name.length() > 0) ? name.substring(0,1).toUpperCase() : "?";
    %>
        <div class="card">
          <div class="avatar"><%= avatar %></div>
          <div class="info">
            <span class="username"><%= name %></span>
            <span class="handle"><%= email %></span>
            <span class="handle">Age: <%= age %>, <%= gender %></span>
          </div>
        </div>
    <%
          } 
      } catch(Exception e) {
        out.println("<p style='color:red'>Error: " + e.getMessage() + "</p>");
      } 
    %>
  </div>

  <!-- Expert Network -->
  <h2>Expert Network</h2>
  <div class="experts">
    <div class="expert-card">
      <div class="expert-avatar">J</div>
      <div class="expert-info">
        <span class="expert-name">Jiabhishek</span>
        <span class="expert-handle">@jiabhishek210</span>
        <span class="expert-role">Fitness Coach</span>
        <div class="expert-rating">★★★★☆ <span>4.8</span></div>
      </div>
      <button class="connect-btn">Connect</button>
    </div>

    <div class="expert-card">
      <div class="expert-avatar">F</div>
      <div class="expert-info">
        <span class="expert-name">Franklin J</span>
        <span class="expert-handle">@franklin_j</span>
        <span class="expert-role">Nutritionist</span>
        <div class="expert-rating">★★★★☆ <span>4.5</span></div>
      </div>
      <button class="connect-btn">Connect</button>
    </div>

    <div class="expert-card">
      <div class="expert-avatar">S</div>
      <div class="expert-info">
        <span class="expert-name">Sophia Lee</span>
        <span class="expert-handle">@sophiafit</span>
        <span class="expert-role">Yoga Instructor</span>
        <div class="expert-rating">★★★★★ <span>5.0</span></div>
      </div>
      <button class="connect-btn">Connect</button>
    </div>
  </div>

</div>
</body>
</html>
