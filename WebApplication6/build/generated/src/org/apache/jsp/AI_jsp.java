package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import db.DB;
import javax.servlet.http.HttpSession;

public final class AI_jsp extends org.apache.jasper.runtime.HttpJspBase
    implements org.apache.jasper.runtime.JspSourceDependent {

  private static final JspFactory _jspxFactory = JspFactory.getDefaultFactory();

  private static java.util.List<String> _jspx_dependants;

  private org.glassfish.jsp.api.ResourceInjector _jspx_resourceInjector;

  public java.util.List<String> getDependants() {
    return _jspx_dependants;
  }

  public void _jspService(HttpServletRequest request, HttpServletResponse response)
        throws java.io.IOException, ServletException {

    PageContext pageContext = null;
    HttpSession session = null;
    ServletContext application = null;
    ServletConfig config = null;
    JspWriter out = null;
    Object page = this;
    JspWriter _jspx_out = null;
    PageContext _jspx_page_context = null;

    try {
      response.setContentType("text/html; charset=UTF-8");
      pageContext = _jspxFactory.getPageContext(this, request, response,
      			null, true, 8192, true);
      _jspx_page_context = pageContext;
      application = pageContext.getServletContext();
      config = pageContext.getServletConfig();
      session = pageContext.getSession();
      out = pageContext.getOut();
      _jspx_out = out;
      _jspx_resourceInjector = (org.glassfish.jsp.api.ResourceInjector) application.getAttribute("com.sun.appserv.jsp.resource.injector");

      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");
      out.write("\n");

    HttpSession sess = request.getSession(true);
    String email = null;

    Double weight = null, sleep = null, temperature = null, hydration = null;
    Integer heartRate = null, steps = null, systolic = null, diastolic = null,
            oxygen = null, calories = null, respiration = null;

    if (sess != null) {
        email = (String) sess.getAttribute("email");  

        if (email != null) {
            try {
               
                Connection con = DB.connection();
                String sql = "SELECT * FROM health_metrics WHERE email=? ORDER BY record_date DESC LIMIT 1";

                PreparedStatement ps = con.prepareStatement(sql);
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

      out.write("\n");
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("  <meta charset=\"UTF-8\" />\n");
      out.write("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"/>\n");
      out.write("  <title>Latest Health Metrics</title>\n");
      out.write("  <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css\">\n");
      out.write("  <style>\n");
      out.write("    :root {\n");
      out.write("      --primary:#2a6b9c; --accent:#7209b7;\n");
      out.write("      --text-primary:#333; --text-secondary:#6c757d;\n");
      out.write("      --bg-gradient:linear-gradient(135deg,#f5f7fa,#e4e7ec);\n");
      out.write("      --card-bg:#fff; --card-shadow:0 6px 15px rgba(0,0,0,0.08);\n");
      out.write("    }\n");
      out.write("    *{margin:0;padding:0;box-sizing:border-box;font-family:'Segoe UI',sans-serif;transition:all .3s;}\n");
      out.write("    body{background:var(--bg-gradient);color:var(--text-primary);min-height:100vh;padding:20px;\n");
      out.write("         font-family: 'Arial', sans-serif;\n");
      out.write("            background-color: #f0f4f8;\n");
      out.write("            color: #333;\n");
      out.write("            background-repeat: no-repeat;\n");
      out.write("            background-size: cover;\n");
      out.write("            background-attachment: fixed;\n");
      out.write("            backdrop-filter: blur(1px);\n");
      out.write("            background-image: url(https://img.freepik.com/premium-photo/woman-practice-yoga-template-white-green-namaste-copy-space_759575-11182.jpg?w=1480);\n");
      out.write("    }\n");
      out.write("    \n");
      out.write("    .container{max-width:1400px;margin:0 auto;padding:20px;}\n");
      out.write("    header{background:linear-gradient(135deg,var(--primary),var(--accent));color:white;padding:25px;\n");
      out.write("      border-radius:20px;margin-bottom:30px;box-shadow:var(--card-shadow);\n");
      out.write("      display:flex;justify-content:space-between;align-items:center;flex-wrap:wrap;}\n");
      out.write("    .dashboard{display:grid;grid-template-columns:repeat(auto-fit,minmax(350px,1fr));gap:30px;}\n");
      out.write("    .card{background:var(--card-bg);border-radius:20px;padding:25px;box-shadow:var(--card-shadow);}\n");
      out.write("    .card-header{margin-bottom:15px;}\n");
      out.write("    .card-title{font-size:1.3rem;font-weight:600;display:flex;align-items:center;}\n");
      out.write("    .metric{margin:10px 0;}\n");
      out.write("    .metric-value{font-size:2.5rem;font-weight:700;}\n");
      out.write("    .metric-unit{margin-left:5px;color:var(--text-secondary);}\n");
      out.write("    footer{text-align:center;margin-top:40px;color:var(--text-secondary);}\n");
      out.write("     .recommendation-box {\n");
      out.write("    background-color: #fff;\n");
      out.write("    padding: 30px 20px;\n");
      out.write("    border-radius: 12px;\n");
      out.write("    box-shadow: 0 6px 15px rgba(0,0,0,0.1);\n");
      out.write("    width: 90%;\n");
      out.write("    margin-left:5%;\n");
      out.write("    margin-right:5%;\n");
      out.write("    margin-bottom: 5%;\n");
      out.write("  }\n");
      out.write("\n");
      out.write("  .recommendation-box h2 {\n");
      out.write("    text-align: center;\n");
      out.write("    margin-bottom: 20px;\n");
      out.write("    color: #2a6b9c;\n");
      out.write("  }\n");
      out.write("\n");
      out.write("  .recommendation-box input,\n");
      out.write("  .recommendation-box select,\n");
      out.write("  .recommendation-box button {\n");
      out.write("    width: 100%;\n");
      out.write("    padding: 10px;\n");
      out.write("    margin-bottom: 15px;\n");
      out.write("    border-radius: 6px;\n");
      out.write("    border: 1px solid #ccc;\n");
      out.write("    font-size: 14px;\n");
      out.write("    box-sizing: border-box;\n");
      out.write("  }\n");
      out.write("\n");
      out.write("  .recommendation-box button {\n");
      out.write("    background-color: #2a6b9c;\n");
      out.write("    color: #fff;\n");
      out.write("    border: none;\n");
      out.write("    cursor: pointer;\n");
      out.write("    font-weight: bold;\n");
      out.write("    transition: 0.3s;\n");
      out.write("  }\n");
      out.write("\n");
      out.write("  .recommendation-box button:hover {\n");
      out.write("    background-color: #1d4e74;\n");
      out.write("  }\n");
      out.write("  </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    \n");
      out.write("    \n");
      out.write("  <div class=\"container\">\n");
      out.write("    <header>\n");
      out.write("      <div>\n");
      out.write("        <h1><i class=\"fas fa-history\"></i> Latest Health Metrics</h1>\n");
      out.write("        <div><i class=\"far fa-calendar-alt\"></i> <span id=\"current-date\">Loading...</span></div>\n");
      out.write("      </div>\n");
      out.write("      <div>\n");
      out.write("        ");
 if (email != null) { 
      out.write("\n");
      out.write("            <p><i class=\"fas fa-user\"></i> Logged in as: <strong>");
      out.print( email );
      out.write("</strong></p>\n");
      out.write("        ");
 } else { 
      out.write("\n");
      out.write("            <p style=\"color:yellow\">⚠ Please login first.</p>\n");
      out.write("        ");
 } 
      out.write("\n");
      out.write("      </div>\n");
      out.write("    </header>\n");
      out.write("\n");
      out.write("       <form class=\"recommendation-box\" action=\"aijsp.jsp\" method=\"post\">\n");
      out.write("  <h2>Recommendation</h2>\n");
      out.write("  <input type=\"number\" name=\"age\" placeholder=\"Enter your age\" min=\"1\" required>\n");
      out.write("  <input type=\"number\" name=\"bmi\" placeholder=\"Enter your BMI\" step=\"0.1\" min=\"1\" required>\n");
      out.write(" <select name=\"goal\" required>\n");
      out.write("  <option value=\"Fitness\">Fitness</option>\n");
      out.write("  <option value=\"Weight_Loss\">Weight_Loss</option>\n");
      out.write("  <option value=\"Weight_Gain\">Weight_Gain</option>\n");
      out.write("</select>\n");
      out.write("  <button type=\"submit\">Submit</button>\n");
      out.write("</form>\n");
      out.write("      \n");
      out.write("    <div class=\"dashboard\">\n");
      out.write("      <div class=\"card\"><div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-weight\"></i> Weight</h2></div><div class=\"metric\"><span class=\"metric-value\">");
      out.print( weight!=null ? weight : "--" );
      out.write("</span><span class=\"metric-unit\">kg</span></div></div>\n");
      out.write("      <div class=\"card\"><div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-heart\"></i> Heart Rate</h2></div><div class=\"metric\"><span class=\"metric-value\">");
      out.print( heartRate!=null ? heartRate : "--" );
      out.write("</span><span class=\"metric-unit\">BPM</span></div></div>\n");
      out.write("      <div class=\"card\"><div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-walking\"></i> Steps</h2></div><div class=\"metric\"><span class=\"metric-value\">");
      out.print( steps!=null ? steps : "--" );
      out.write("</span><span class=\"metric-unit\">steps</span></div></div>\n");
      out.write("      <div class=\"card\"><div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-tachometer-alt\"></i> Blood Pressure</h2></div><div class=\"metric\">Systolic: <span class=\"metric-value\">");
      out.print( systolic!=null ? systolic : "--" );
      out.write("</span> mmHg</div><div class=\"metric\">Diastolic: <span class=\"metric-value\">");
      out.print( diastolic!=null ? diastolic : "--" );
      out.write("</span> mmHg</div></div>\n");
      out.write("      <div class=\"card\"><div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-lungs\"></i> Oxygen</h2></div><div class=\"metric\"><span class=\"metric-value\">");
      out.print( oxygen!=null ? oxygen : "--" );
      out.write("</span><span class=\"metric-unit\">% SpO₂</span></div></div>\n");
      out.write("      <div class=\"card\"><div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-bed\"></i> Sleep</h2></div><div class=\"metric\"><span class=\"metric-value\">");
      out.print( sleep!=null ? sleep : "--" );
      out.write("</span><span class=\"metric-unit\">hours</span></div></div>\n");
      out.write("      <div class=\"card\"><div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-fire\"></i> Calories</h2></div><div class=\"metric\"><span class=\"metric-value\">");
      out.print( calories!=null ? calories : "--" );
      out.write("</span><span class=\"metric-unit\">kcal</span></div></div>\n");
      out.write("      <div class=\"card\"><div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-thermometer-half\"></i> Temperature</h2></div><div class=\"metric\"><span class=\"metric-value\">");
      out.print( temperature!=null ? temperature : "--" );
      out.write("</span><span class=\"metric-unit\">°C</span></div></div>\n");
      out.write("      <div class=\"card\"><div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-tint\"></i> Hydration</h2></div><div class=\"metric\"><span class=\"metric-value\">");
      out.print( hydration!=null ? hydration : "--" );
      out.write("</span><span class=\"metric-unit\">L</span></div></div>\n");
      out.write("      <div class=\"card\"><div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-wind\"></i> Respiration</h2></div><div class=\"metric\"><span class=\"metric-value\">");
      out.print( respiration!=null ? respiration : "--" );
      out.write("</span><span class=\"metric-unit\">breaths/min</span></div></div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <footer><p>&copy; 2025 Health Metrics Dashboard</p></footer>\n");
      out.write("  </div>\n");
      out.write("\n");
      out.write("   \n");
      out.write("    \n");
      out.write("  <script>\n");
      out.write("    function updateDate(){\n");
      out.write("      const now=new Date();\n");
      out.write("      document.getElementById('current-date').textContent =\n");
      out.write("        now.toLocaleDateString('en-US',{weekday:'long',year:'numeric',month:'long',day:'numeric'});\n");
      out.write("    }\n");
      out.write("    document.addEventListener('DOMContentLoaded',updateDate);\n");
      out.write("  </script>\n");
      out.write("</body>\n");
      out.write("</html>\n");
    } catch (Throwable t) {
      if (!(t instanceof SkipPageException)){
        out = _jspx_out;
        if (out != null && out.getBufferSize() != 0)
          out.clearBuffer();
        if (_jspx_page_context != null) _jspx_page_context.handlePageException(t);
        else throw new ServletException(t);
      }
    } finally {
      _jspxFactory.releasePageContext(_jspx_page_context);
    }
  }
}
