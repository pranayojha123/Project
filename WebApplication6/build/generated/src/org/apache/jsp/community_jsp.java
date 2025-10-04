package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import db.DB;

public final class community_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("\n");
      out.write("<!DOCTYPE html>\n");
      out.write("<html lang=\"en\">\n");
      out.write("<head>\n");
      out.write("  <meta charset=\"UTF-8\">\n");
      out.write("  <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("  <title>Fitness Members & Expert Network</title>\n");
      out.write("  <style>\n");
      out.write("    body {\n");
      out.write("      font-family: \"Segoe UI\", Arial, sans-serif;\n");
      out.write("      margin: 0;\n");
      out.write("      background: url(\"https://img.freepik.com/premium-photo/woman-practice-yoga-template-white-green-namaste-copy-space_759575-11182.jpg?w=1480\") no-repeat center center/cover;\n");
      out.write("      color: #222;\n");
      out.write("      display: flex;\n");
      out.write("      justify-content: center;\n");
      out.write("      padding: 40px 15px;\n");
      out.write("    }\n");
      out.write("    .container {\n");
      out.write("      width: 100%;\n");
      out.write("      max-width: 750px;\n");
      out.write("      background: rgba(255, 255, 255, 0.7);\n");
      out.write("      backdrop-filter: blur(8px);\n");
      out.write("      border-radius: 18px;\n");
      out.write("      padding: 25px 30px;\n");
      out.write("      box-shadow: 0 8px 30px rgba(0, 0, 0, 0.15);\n");
      out.write("    }\n");
      out.write("    h2 {\n");
      out.write("      text-align: center;\n");
      out.write("      margin: 25px 0 15px;\n");
      out.write("      font-size: 22px;\n");
      out.write("      color: #2563eb;\n");
      out.write("      letter-spacing: 0.5px;\n");
      out.write("    }\n");
      out.write("\n");
      out.write("    /* Members List */\n");
      out.write("    .list { display: flex; flex-direction: column; gap: 15px; }\n");
      out.write("    .card {\n");
      out.write("      display: flex;\n");
      out.write("      align-items: center;\n");
      out.write("      background: rgba(255, 255, 255, 0.85);\n");
      out.write("      border-radius: 12px;\n");
      out.write("      padding: 14px 18px;\n");
      out.write("      transition: 0.3s;\n");
      out.write("    }\n");
      out.write("    .card:hover {\n");
      out.write("      transform: translateY(-3px);\n");
      out.write("      box-shadow: 0 8px 20px rgba(0, 0, 0, 0.12);\n");
      out.write("      background: rgba(255, 255, 255, 0.95);\n");
      out.write("    }\n");
      out.write("    .avatar {\n");
      out.write("      width: 48px;\n");
      out.write("      height: 48px;\n");
      out.write("      border-radius: 50%;\n");
      out.write("      background: linear-gradient(135deg, #34d399, #2563eb);\n");
      out.write("      color: white;\n");
      out.write("      display: flex;\n");
      out.write("      align-items: center;\n");
      out.write("      justify-content: center;\n");
      out.write("      font-size: 18px;\n");
      out.write("      font-weight: bold;\n");
      out.write("      margin-right: 15px;\n");
      out.write("      flex-shrink: 0;\n");
      out.write("    }\n");
      out.write("    .info { display: flex; flex-direction: column; }\n");
      out.write("    .username { font-weight: 600; font-size: 15px; }\n");
      out.write("    .handle { font-size: 13px; color: #666; }\n");
      out.write("\n");
      out.write("    /* Expert Network */\n");
      out.write("    .experts {\n");
      out.write("      display: flex;\n");
      out.write("      flex-direction: column;\n");
      out.write("      gap: 15px;\n");
      out.write("      margin-top: 20px;\n");
      out.write("    }\n");
      out.write("    .expert-card {\n");
      out.write("      display: flex;\n");
      out.write("      align-items: center;\n");
      out.write("      justify-content: space-between;\n");
      out.write("      background: rgba(255, 255, 255, 0.85);\n");
      out.write("      padding: 15px 20px;\n");
      out.write("      border-radius: 14px;\n");
      out.write("      box-shadow: 0 5px 15px rgba(0,0,0,0.08);\n");
      out.write("      transition: 0.3s;\n");
      out.write("    }\n");
      out.write("    .expert-card:hover {\n");
      out.write("      transform: translateY(-4px);\n");
      out.write("      background: rgba(255,255,255,0.95);\n");
      out.write("    }\n");
      out.write("    .expert-avatar {\n");
      out.write("      width: 50px;\n");
      out.write("      height: 50px;\n");
      out.write("      border-radius: 50%;\n");
      out.write("      background: linear-gradient(135deg,#2563eb,#34d399);\n");
      out.write("      color: white;\n");
      out.write("      font-size: 20px;\n");
      out.write("      font-weight: bold;\n");
      out.write("      display: flex;\n");
      out.write("      align-items: center;\n");
      out.write("      justify-content: center;\n");
      out.write("      margin-right: 15px;\n");
      out.write("      flex-shrink: 0;\n");
      out.write("    }\n");
      out.write("    .expert-info {\n");
      out.write("      flex: 1;\n");
      out.write("      display: flex;\n");
      out.write("      flex-direction: column;\n");
      out.write("    }\n");
      out.write("    .expert-name {\n");
      out.write("      font-weight: 600;\n");
      out.write("      font-size: 16px;\n");
      out.write("    }\n");
      out.write("    .expert-handle {\n");
      out.write("      font-size: 13px;\n");
      out.write("      color: #666;\n");
      out.write("    }\n");
      out.write("    .expert-role {\n");
      out.write("      font-size: 13px;\n");
      out.write("      font-style: italic;\n");
      out.write("      color: #2563eb;\n");
      out.write("    }\n");
      out.write("    .expert-rating {\n");
      out.write("      font-size: 14px;\n");
      out.write("      color: #f59e0b;\n");
      out.write("      margin-top: 4px;\n");
      out.write("    }\n");
      out.write("    .connect-btn {\n");
      out.write("      background: #2563eb;\n");
      out.write("      color: white;\n");
      out.write("      border: none;\n");
      out.write("      padding: 7px 14px;\n");
      out.write("      border-radius: 8px;\n");
      out.write("      cursor: pointer;\n");
      out.write("      font-size: 13px;\n");
      out.write("      transition: 0.3s;\n");
      out.write("    }\n");
      out.write("    .connect-btn:hover {\n");
      out.write("      background: #1d4ed8;\n");
      out.write("    }\n");
      out.write("  </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("<div class=\"container\">\n");
      out.write("\n");
      out.write("  <!-- Fitness Members -->\n");
      out.write("  <h2>Fitness Members</h2>\n");
      out.write("  <div class=\"list\">\n");
      out.write("    ");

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
    
      out.write("\n");
      out.write("        <div class=\"card\">\n");
      out.write("          <div class=\"avatar\">");
      out.print( avatar );
      out.write("</div>\n");
      out.write("          <div class=\"info\">\n");
      out.write("            <span class=\"username\">");
      out.print( name );
      out.write("</span>\n");
      out.write("            <span class=\"handle\">");
      out.print( email );
      out.write("</span>\n");
      out.write("            <span class=\"handle\">Age: ");
      out.print( age );
      out.write(',');
      out.write(' ');
      out.print( gender );
      out.write("</span>\n");
      out.write("          </div>\n");
      out.write("        </div>\n");
      out.write("    ");

          } 
      } catch(Exception e) {
        out.println("<p style='color:red'>Error: " + e.getMessage() + "</p>");
      } 
    
      out.write("\n");
      out.write("  </div>\n");
      out.write("\n");
      out.write("  <!-- Expert Network -->\n");
      out.write("  <h2>Expert Network</h2>\n");
      out.write("  <div class=\"experts\">\n");
      out.write("    <div class=\"expert-card\">\n");
      out.write("      <div class=\"expert-avatar\">J</div>\n");
      out.write("      <div class=\"expert-info\">\n");
      out.write("        <span class=\"expert-name\">Jiabhishek</span>\n");
      out.write("        <span class=\"expert-handle\">@jiabhishek210</span>\n");
      out.write("        <span class=\"expert-role\">Fitness Coach</span>\n");
      out.write("        <div class=\"expert-rating\">★★★★☆ <span>4.8</span></div>\n");
      out.write("      </div>\n");
      out.write("      <button class=\"connect-btn\">Connect</button>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div class=\"expert-card\">\n");
      out.write("      <div class=\"expert-avatar\">F</div>\n");
      out.write("      <div class=\"expert-info\">\n");
      out.write("        <span class=\"expert-name\">Franklin J</span>\n");
      out.write("        <span class=\"expert-handle\">@franklin_j</span>\n");
      out.write("        <span class=\"expert-role\">Nutritionist</span>\n");
      out.write("        <div class=\"expert-rating\">★★★★☆ <span>4.5</span></div>\n");
      out.write("      </div>\n");
      out.write("      <button class=\"connect-btn\">Connect</button>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    <div class=\"expert-card\">\n");
      out.write("      <div class=\"expert-avatar\">S</div>\n");
      out.write("      <div class=\"expert-info\">\n");
      out.write("        <span class=\"expert-name\">Sophia Lee</span>\n");
      out.write("        <span class=\"expert-handle\">@sophiafit</span>\n");
      out.write("        <span class=\"expert-role\">Yoga Instructor</span>\n");
      out.write("        <div class=\"expert-rating\">★★★★★ <span>5.0</span></div>\n");
      out.write("      </div>\n");
      out.write("      <button class=\"connect-btn\">Connect</button>\n");
      out.write("    </div>\n");
      out.write("  </div>\n");
      out.write("\n");
      out.write("</div>\n");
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
