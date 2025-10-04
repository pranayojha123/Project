<%@ page import="java.sql.*" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%@ page import="db.DB" %>

<%
    // ? Fetch session and user email
    HttpSession sess = request.getSession(true);
    String email = null;

    Double weight = null, sleep = null, temperature = null, hydration = null;
    Integer heartRate = null, steps = null, systolic = null, diastolic = null,
            oxygen = null, calories = null, respiration = null;

    if (sess != null) {
        email = (String) sess.getAttribute("email");

        if (email != null) {
            try {
               Connection conn=DB.connection();
                String sql = "SELECT * FROM health_metrics WHERE email=? ORDER BY record_date DESC LIMIT 1";
                PreparedStatement ps = conn.prepareStatement(sql);
                ps.setString(1, email);
                ResultSet rs = ps.executeQuery();

                if (rs.next()) {
                    weight = rs.getDouble("weight_kg");
                    heartRate = rs.getInt("heart_rate_bpm");
                    steps = rs.getInt("steps");
                    systolic = rs.getInt("systolic_mmHg");
                    diastolic = rs.getInt("diastolic_mmHg");
                    oxygen = rs.getInt("oxygen_spo2");
                    sleep = rs.getDouble("sleep_hours");
                    calories = rs.getInt("calories_kcal");
                    temperature = rs.getDouble("temperature_c");
                    hydration = rs.getDouble("hydration_l");
                    respiration = rs.getInt("respiration_bpm");
                }

                

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
%>


<!DOCTYPE html>
<html lang="en">
<head>
  <meta charset="UTF-8" />
  <meta name="viewport" content="width=device-width, initial-scale=1.0"/>
  <title>Health Metrics Dashboard</title>
  <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
  <style>
    :root {
      --primary:#2a6b9c; --accent:#7209b7;
      --text-primary:#333; --text-secondary:#6c757d;
      --bg-gradient:linear-gradient(135deg,#f5f7fa,#e4e7ec);
      --card-bg:#fff; --card-shadow:0 6px 15px rgba(0,0,0,0.08);
    }
    *{margin:0;padding:0;box-sizing:border-box;font-family:'Segoe UI',sans-serif;transition:all .3s;}
    body{background:var(--bg-gradient);color:var(--text-primary);min-height:100vh;padding:20px;
    font-family: 'Arial', sans-serif;
            background-color: #f0f4f8;
            color: #333;
            background-repeat: no-repeat;
            background-size: cover;
            background-attachment: fixed;
            backdrop-filter: blur(1px);
            background-image: url(https://img.freepik.com/premium-photo/woman-practice-yoga-template-white-green-namaste-copy-space_759575-11182.jpg?w=1480);}
    
    .container{max-width:1400px;margin:0 auto;padding:20px;}
    header{background:linear-gradient(135deg,var(--primary),var(--accent));color:white;padding:25px;
      border-radius:20px;margin-bottom:30px;box-shadow:var(--card-shadow);
      display:flex;justify-content:space-between;align-items:center;flex-wrap:wrap;}
    .dashboard{display:grid;grid-template-columns:repeat(auto-fit,minmax(350px,1fr));gap:30px;}
    .card{background:var(--card-bg);border-radius:20px;padding:25px;box-shadow:var(--card-shadow);}
    .card-header{margin-bottom:15px;}
    .card-title{font-size:1.3rem;font-weight:600;display:flex;align-items:center;}
    .metric{margin:10px 0;}
    .metric-value{font-size:2.5rem;font-weight:700;}
    .metric-unit{margin-left:5px;color:var(--text-secondary);}
    .input-group input{width:100%;padding:10px;border-radius:8px;border:1px solid #ccc;margin-top:10px;}
    footer{text-align:center;margin-top:40px;color:var(--text-secondary);}
    .submit-area{text-align:center;margin-top:40px;}
    .submit-area button{background:var(--primary);color:white;padding:12px 30px;font-size:1.1rem;
      border:none;border-radius:10px;cursor:pointer;}
    .submit-area button:hover{background:var(--accent);}
  </style>
</head>
<body>
  <div class="container">
    <header>
      <div>
        <h1><i class="fas fa-heartbeat"></i> Health Metrics Dashboard</h1>
        <div><i class="far fa-calendar-alt"></i> <span id="current-date">Loading...</span></div>
      </div>
      <div>
        <% if (email != null) { %>
            <p><i class="fas fa-user"></i> Logged in as: <strong><%= email %></strong></p>
        <% } %>
      </div>
    </header>

    <!-- Start of the form -->
    <form id="health-form" action="bmi" method="post">
      <div class="dashboard">

        <!-- Weight -->
        <div class="card">
          <div class="card-header"><h2 class="card-title"><i class="fas fa-weight"></i> Weight</h2></div>
          <div class="metric"><span class="metric-value"><%= weight!=null ? weight : "--" %></span><span class="metric-unit">kg</span></div>
          <div class="input-group"><input type="number" name="weight" value="<%= weight!=null ? weight : "" %>" placeholder="Weight (kg)" step="0.1"></div>
        </div>

        <!-- Heart -->
        <div class="card">
          <div class="card-header"><h2 class="card-title"><i class="fas fa-heart"></i> Heart Rate</h2></div>
          <div class="metric"><span class="metric-value"><%= heartRate!=null ? heartRate : "--" %></span><span class="metric-unit">BPM</span></div>
          <div class="input-group"><input type="number" name="heartRate" value="<%= heartRate!=null ? heartRate : "" %>" placeholder="Heart rate (BPM)"></div>
        </div>

        <!-- Steps -->
        <div class="card">
          <div class="card-header"><h2 class="card-title"><i class="fas fa-walking"></i> Steps</h2></div>
          <div class="metric"><span class="metric-value"><%= steps!=null ? steps : "--" %></span><span class="metric-unit">steps</span></div>
          <div class="input-group"><input type="number" name="steps" value="<%= steps!=null ? steps : "" %>" placeholder="Add steps"></div>
        </div>

        <!-- Blood Pressure -->
        <div class="card">
          <div class="card-header"><h2 class="card-title"><i class="fas fa-tachometer-alt"></i> Blood Pressure</h2></div>
          <div class="metric">Systolic: <span class="metric-value"><%= systolic!=null ? systolic : "--" %></span> mmHg</div>
          <div class="metric">Diastolic: <span class="metric-value"><%= diastolic!=null ? diastolic : "--" %></span> mmHg</div>
          <div class="input-group">
            <input type="number" name="systolic" value="<%= systolic!=null ? systolic : "" %>" placeholder="Systolic">
            <input type="number" name="diastolic" value="<%= diastolic!=null ? diastolic : "" %>" placeholder="Diastolic">
          </div>
        </div>

        <!-- Oxygen -->
        <div class="card">
          <div class="card-header"><h2 class="card-title"><i class="fas fa-lungs"></i> Oxygen</h2></div>
          <div class="metric"><span class="metric-value"><%= oxygen!=null ? oxygen : "--" %></span><span class="metric-unit">% SpO?</span></div>
          <div class="input-group"><input type="number" name="oxygen" value="<%= oxygen!=null ? oxygen : "" %>" placeholder="SpO? %"></div>
        </div>

        <!-- Sleep -->
        <div class="card">
          <div class="card-header"><h2 class="card-title"><i class="fas fa-bed"></i> Sleep</h2></div>
          <div class="metric"><span class="metric-value"><%= sleep!=null ? sleep : "--" %></span><span class="metric-unit">hours</span></div>
          <div class="input-group"><input type="number" name="sleep" value="<%= sleep!=null ? sleep : "" %>" placeholder="Total hours"></div>
        </div>

        <!-- Calories -->
        <div class="card">
          <div class="card-header"><h2 class="card-title"><i class="fas fa-fire"></i> Calories</h2></div>
          <div class="metric"><span class="metric-value"><%= calories!=null ? calories : "--" %></span><span class="metric-unit">kcal</span></div>
          <div class="input-group"><input type="number" name="calories" value="<%= calories!=null ? calories : "" %>" placeholder="Add calories"></div>
        </div>

        <!-- Temperature -->
        <div class="card">
          <div class="card-header"><h2 class="card-title"><i class="fas fa-thermometer-half"></i> Temperature</h2></div>
          <div class="metric"><span class="metric-value"><%= temperature!=null ? temperature : "--" %></span><span class="metric-unit">°C</span></div>
          <div class="input-group"><input type="number" name="temperature" value="<%= temperature!=null ? temperature : "" %>" placeholder="Temperature °C"></div>
        </div>

        <!-- Hydration -->
        <div class="card">
          <div class="card-header"><h2 class="card-title"><i class="fas fa-tint"></i> Hydration</h2></div>
          <div class="metric"><span class="metric-value"><%= hydration!=null ? hydration : "--" %></span><span class="metric-unit">L</span></div>
          <div class="input-group"><input type="number" step="0.1" name="hydration" value="<%= hydration!=null ? hydration : "" %>" placeholder="Water intake (L)"></div>
        </div>

        <!-- Respiration -->
        <div class="card">
          <div class="card-header"><h2 class="card-title"><i class="fas fa-wind"></i> Respiration</h2></div>
          <div class="metric"><span class="metric-value"><%= respiration!=null ? respiration : "--" %></span><span class="metric-unit">breaths/min</span></div>
          <div class="input-group"><input type="number" name="respiration" value="<%= respiration!=null ? respiration : "" %>" placeholder="Respiration rate"></div>
        </div>
      </div>

      <!-- Submit Button -->
      <div class="submit-area">
        <button type="submit"><i class="fas fa-paper-plane"></i> Submit All Metrics</button>
      </div>
    </form>

    <footer><p>&copy; 2025 Health Metrics Dashboard</p></footer>
  </div>

  <script>
    function updateDate(){
      const now=new Date();
      document.getElementById('current-date').textContent =
        now.toLocaleDateString('en-US',{weekday:'long',year:'numeric',month:'long',day:'numeric'});
    }
    document.addEventListener('DOMContentLoaded',updateDate);
  </script>
</body>
</html>
