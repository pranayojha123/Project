package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class bmi_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      response.setContentType("text/html;charset=UTF-8");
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
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("  <meta charset=\"UTF-8\" />\n");
      out.write("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"/>\n");
      out.write("  <title>Health Metrics Dashboard</title>\n");
      out.write("  <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css\">\n");
      out.write("\n");
      out.write("  <style>\n");
      out.write("    :root {\n");
      out.write("      --primary:#2a6b9c; --accent:#7209b7;\n");
      out.write("      --text-primary:#333; --text-secondary:#6c757d;\n");
      out.write("      --bg-gradient:linear-gradient(135deg,#f5f7fa,#e4e7ec);\n");
      out.write("      --card-bg:#fff; --card-shadow:0 6px 15px rgba(0,0,0,0.08);\n");
      out.write("    }\n");
      out.write("    *{margin:0;padding:0;box-sizing:border-box;font-family:'Segoe UI',sans-serif;transition:all .3s;}\n");
      out.write("    body{background:var(--bg-gradient);color:var(--text-primary);min-height:100vh;padding:20px;}\n");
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
      out.write("    .input-group input{width:100%;padding:10px;border-radius:8px;border:1px solid #ccc;margin-top:10px;}\n");
      out.write("    footer{text-align:center;margin-top:40px;color:var(--text-secondary);}\n");
      out.write("    .submit-area{text-align:center;margin-top:40px;}\n");
      out.write("    .submit-area button{background:var(--primary);color:white;padding:12px 30px;font-size:1.1rem;\n");
      out.write("      border:none;border-radius:10px;cursor:pointer;}\n");
      out.write("    .submit-area button:hover{background:var(--accent);}\n");
      out.write("  </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("  <div class=\"container\">\n");
      out.write("    <header>\n");
      out.write("      <div>\n");
      out.write("        <h1><i class=\"fas fa-heartbeat\"></i> Health Metrics Dashboard</h1>\n");
      out.write("        <div><i class=\"far fa-calendar-alt\"></i> <span id=\"current-date\">Loading...</span></div>\n");
      out.write("      </div>\n");
      out.write("    </header>\n");
      out.write("\n");
      out.write("    <!-- Start of the form -->\n");
      out.write("    <form id=\"health-form\" action=\"/submit\" method=\"post\">\n");
      out.write("      <div class=\"dashboard\">\n");
      out.write("        <!-- Weight -->\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-weight\"></i> Weight</h2></div>\n");
      out.write("          <div class=\"metric\"><span class=\"metric-value\" id=\"weight-value\">72.5</span><span class=\"metric-unit\">kg</span></div>\n");
      out.write("          <div class=\"input-group\"><input type=\"number\" name=\"weight\" id=\"weight-input\" placeholder=\"Weight (kg)\" step=\"0.1\"></div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <!-- Heart -->\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-heart\"></i> Heart Rate</h2></div>\n");
      out.write("          <div class=\"metric\"><span class=\"metric-value\" id=\"heart-rate-value\">68</span><span class=\"metric-unit\">BPM</span></div>\n");
      out.write("          <div class=\"input-group\"><input type=\"number\" name=\"heartRate\" id=\"heart-input\" placeholder=\"Heart rate (BPM)\"></div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <!-- Steps -->\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-walking\"></i> Steps</h2></div>\n");
      out.write("          <div class=\"metric\"><span class=\"metric-value\" id=\"steps-value\">8000</span><span class=\"metric-unit\">steps</span></div>\n");
      out.write("          <div class=\"input-group\"><input type=\"number\" name=\"steps\" id=\"steps-input\" placeholder=\"Add steps\"></div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <!-- Blood Pressure -->\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-tachometer-alt\"></i> Blood Pressure</h2></div>\n");
      out.write("          <div class=\"metric\">Systolic: <span class=\"metric-value\" id=\"systolic-value\">120</span> mmHg</div>\n");
      out.write("          <div class=\"metric\">Diastolic: <span class=\"metric-value\" id=\"diastolic-value\">80</span> mmHg</div>\n");
      out.write("          <div class=\"input-group\">\n");
      out.write("            <input type=\"number\" name=\"systolic\" id=\"systolic-input\" placeholder=\"Systolic\">\n");
      out.write("            <input type=\"number\" name=\"diastolic\" id=\"diastolic-input\" placeholder=\"Diastolic\">\n");
      out.write("          </div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <!-- Oxygen -->\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-lungs\"></i> Oxygen</h2></div>\n");
      out.write("          <div class=\"metric\"><span class=\"metric-value\" id=\"oxygen-value\">98</span><span class=\"metric-unit\">% SpO₂</span></div>\n");
      out.write("          <div class=\"input-group\"><input type=\"number\" name=\"oxygen\" id=\"oxygen-input\" placeholder=\"SpO₂ %\"></div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <!-- Sleep -->\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-bed\"></i> Sleep</h2></div>\n");
      out.write("          <div class=\"metric\"><span class=\"metric-value\" id=\"sleep-value\">7.5</span><span class=\"metric-unit\">hours</span></div>\n");
      out.write("          <div class=\"metric\">Deep: <span class=\"metric-value\" id=\"deep-sleep-value\">2.0</span> h |\n");
      out.write("               Light: <span class=\"metric-value\" id=\"light-sleep-value\">5.5</span> h</div>\n");
      out.write("          <div class=\"input-group\"><input type=\"number\" name=\"sleep\" id=\"sleep-input\" placeholder=\"Total hours\"></div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <!-- Calories -->\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-fire\"></i> Calories</h2></div>\n");
      out.write("          <div class=\"metric\"><span class=\"metric-value\" id=\"calories-value\">2450</span><span class=\"metric-unit\">kcal</span></div>\n");
      out.write("          <div class=\"input-group\"><input type=\"number\" name=\"calories\" id=\"calories-input\" placeholder=\"Add calories\"></div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <!-- Temperature -->\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-thermometer-half\"></i> Temperature</h2></div>\n");
      out.write("          <div class=\"metric\"><span class=\"metric-value\" id=\"temperature-value\">36.8</span><span class=\"metric-unit\">°C</span></div>\n");
      out.write("          <div class=\"input-group\"><input type=\"number\" name=\"temperature\" id=\"temp-input\" placeholder=\"Temperature °C\"></div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <!-- Hydration -->\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-tint\"></i> Hydration</h2></div>\n");
      out.write("          <div class=\"metric\"><span class=\"metric-value\" id=\"hydration-value\">1.8</span><span class=\"metric-unit\">L</span></div>\n");
      out.write("          <div class=\"input-group\"><input type=\"number\" name=\"hydration\" id=\"water-input\" placeholder=\"Water intake (L)\" step=\"0.1\"></div>\n");
      out.write("        </div>\n");
      out.write("\n");
      out.write("        <!-- Respiration -->\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"card-header\"><h2 class=\"card-title\"><i class=\"fas fa-wind\"></i> Respiration</h2></div>\n");
      out.write("          <div class=\"metric\"><span class=\"metric-value\" id=\"respiration-value\">16</span><span class=\"metric-unit\">breaths/min</span></div>\n");
      out.write("          <div class=\"input-group\"><input type=\"number\" name=\"respiration\" id=\"resp-input\" placeholder=\"Respiration rate\"></div>\n");
      out.write("        </div>\n");
      out.write("      </div>\n");
      out.write("\n");
      out.write("      <!-- Submit Button -->\n");
      out.write("      <div class=\"submit-area\">\n");
      out.write("        <button type=\"submit\"><i class=\"fas fa-paper-plane\"></i> Submit All Metrics</button>\n");
      out.write("      </div>\n");
      out.write("    </form>\n");
      out.write("\n");
      out.write("    <footer><p>&copy; 2025 Health Metrics Dashboard</p></footer>\n");
      out.write("  </div>\n");
      out.write("\n");
      out.write("  <script>\n");
      out.write("    function updateDate(){\n");
      out.write("      const now=new Date();\n");
      out.write("      document.getElementById('current-date').textContent =\n");
      out.write("        now.toLocaleDateString('en-US',{weekday:'long',year:'numeric',month:'long',day:'numeric'});\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    function bindInstantUpdate(inputId,valueId,fn){\n");
      out.write("      const inp=document.getElementById(inputId);\n");
      out.write("      inp?.addEventListener('input',()=>{\n");
      out.write("        if(inp.value!==''){\n");
      out.write("          document.getElementById(valueId).textContent = fn(inp.value);\n");
      out.write("        }\n");
      out.write("      });\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    document.addEventListener('DOMContentLoaded',()=>{\n");
      out.write("      updateDate();\n");
      out.write("      bindInstantUpdate('weight-input','weight-value',v=>parseFloat(v).toFixed(1));\n");
      out.write("      bindInstantUpdate('heart-input','heart-rate-value',v=>parseInt(v));\n");
      out.write("      bindInstantUpdate('steps-input','steps-value',v=>parseInt(v)+parseInt(document.getElementById('steps-value').textContent));\n");
      out.write("      document.getElementById('systolic-input')?.addEventListener('input',e=>document.getElementById('systolic-value').textContent=parseInt(e.target.value));\n");
      out.write("      document.getElementById('diastolic-input')?.addEventListener('input',e=>document.getElementById('diastolic-value').textContent=parseInt(e.target.value));\n");
      out.write("      bindInstantUpdate('oxygen-input','oxygen-value',v=>parseInt(v));\n");
      out.write("      document.getElementById('sleep-input')?.addEventListener('input',e=>{\n");
      out.write("        const t=parseFloat(e.target.value);\n");
      out.write("        if(!isNaN(t)){\n");
      out.write("          document.getElementById('sleep-value').textContent=t.toFixed(1);\n");
      out.write("          const deep=(t*0.25).toFixed(1);\n");
      out.write("          document.getElementById('deep-sleep-value').textContent=deep;\n");
      out.write("          document.getElementById('light-sleep-value').textContent=(t-deep).toFixed(1);\n");
      out.write("        }\n");
      out.write("      });\n");
      out.write("      bindInstantUpdate('calories-input','calories-value',v=>parseInt(v)+parseInt(document.getElementById('calories-value').textContent));\n");
      out.write("      bindInstantUpdate('temp-input','temperature-value',v=>parseFloat(v).toFixed(1));\n");
      out.write("      bindInstantUpdate('water-input','hydration-value',v=>(parseFloat(v)+parseFloat(document.getElementById('hydration-value').textContent)).toFixed(1));\n");
      out.write("      bindInstantUpdate('resp-input','respiration-value',v=>parseInt(v));\n");
      out.write("    });\n");
      out.write("\n");
      out.write("    // Optional JavaScript to handle form submission for preview\n");
      out.write("    document.getElementById('health-form').addEventListener('submit',e=>{\n");
      out.write("      e.preventDefault(); // remove this line to actually POST to /submit\n");
      out.write("      const data = Object.fromEntries(new FormData(e.target).entries());\n");
      out.write("      console.log(data);\n");
      out.write("      alert('Form submitted! Check the console for collected data.');\n");
      out.write("    });\n");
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
