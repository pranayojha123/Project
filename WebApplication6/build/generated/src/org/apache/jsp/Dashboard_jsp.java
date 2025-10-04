package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;

public final class Dashboard_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("\n");
      out.write("<head>\n");
      out.write("    <meta charset=\"UTF-8\">\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">\n");
      out.write("    <title>Health & Wellness Dashboard</title>\n");
      out.write("    <link rel=\"stylesheet\" href=\"styles.css\">\n");
      out.write("    <link rel=\"stylesheet\" href=\"https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css\">\n");
      out.write("    <style>\n");
      out.write("        * {\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            box-sizing: border-box;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        body {\n");
      out.write("            font-family: 'Arial', sans-serif;\n");
      out.write("            background-color: #f0f4f8;\n");
      out.write("            color: #333;\n");
      out.write("            background-repeat: no-repeat;\n");
      out.write("            background-size: cover;\n");
      out.write("            background-attachment: fixed;\n");
      out.write("            backdrop-filter: blur(1px);\n");
      out.write("            background-image: url(https://img.freepik.com/premium-photo/woman-practice-yoga-template-white-green-namaste-copy-space_759575-11182.jpg?w=1480);\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .container {\n");
      out.write("            max-width: 1200px;\n");
      out.write("            margin: auto;\n");
      out.write("            padding: 20px;\n");
      out.write("            text-align: center;\n");
      out.write("            margin-top: 150px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        h1 {\n");
      out.write("            font-size: 2rem;\n");
      out.write("            margin-bottom: 30px;\n");
      out.write("            color: #2c3e50;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .grid {\n");
      out.write("            display: grid;\n");
      out.write("            grid-template-columns: auto auto auto;\n");
      out.write("            gap: 50px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .card {\n");
      out.write("            background-color: white;\n");
      out.write("            padding: 30px;\n");
      out.write("            border-radius: 12px;\n");
      out.write("            box-shadow: 0 4px 12px rgba(0, 0, 0, 0.1);\n");
      out.write("            display: flex;\n");
      out.write("            flex-direction: column;\n");
      out.write("            align-items: center;\n");
      out.write("            justify-content: center;\n");
      out.write("            transition: transform 0.2s ease, box-shadow 0.2s ease;\n");
      out.write("            cursor: pointer;\n");
      out.write("            border: none;\n");
      out.write("            width: 100%;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .card i {\n");
      out.write("            font-size: 2.5rem;\n");
      out.write("            color: #7fb696de;\n");
      out.write("            margin-bottom: 10px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .card span {\n");
      out.write("            font-size: 1.1rem;\n");
      out.write("            font-weight: 500;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .card:hover {\n");
      out.write("            transform: translateY(-5px);\n");
      out.write("            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);\n");
      out.write("            background-color: #caffdfc5;\n");
      out.write("            color: #244d35;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        @media (max-width: 600px) {\n");
      out.write("            .card {\n");
      out.write("                padding: 20px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            h1 {\n");
      out.write("                font-size: 1.5rem;\n");
      out.write("            }\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("\n");
      out.write("<body>\n");
      out.write("    <div class=\"container\">\n");
      out.write("        <h1><i class=\"fas fa-leaf\"></i> Health & Wellness Dashboard</h1>\n");
      out.write("\n");
      out.write("        <!-- FORM to send button click to DashboardHandler -->\n");
      out.write("        <form action=\"DashboardHandler\" method=\"post\">\n");
      out.write("            <div class=\"grid\">\n");
      out.write("                <button type=\"submit\" name=\"action\" value=\"profile\" class=\"card\">\n");
      out.write("                    <i class=\"fas fa-user\"></i><span>Profile Setup</span>\n");
      out.write("                </button>\n");
      out.write("\n");
      out.write("                <button type=\"submit\" name=\"action\" value=\"biometric\" class=\"card\">\n");
      out.write("                    <i class=\"fas fa-heartbeat\"></i><span>Biometric Dashboard</span>\n");
      out.write("                </button>\n");
      out.write("\n");
      out.write("                <button type=\"submit\" name=\"action\" value=\"ai\" class=\"card\">\n");
      out.write("                    <i class=\"fas fa-brain\"></i><span>AI Recommendations</span>\n");
      out.write("                </button>\n");
      out.write("\n");
      out.write("                <button type=\"submit\" name=\"action\" value=\"progress\" class=\"card\">\n");
      out.write("                    <i class=\"fas fa-chart-line\"></i><span>Progress Tracking</span>\n");
      out.write("                </button>\n");
      out.write("\n");
      out.write("                <button type=\"submit\" name=\"action\" value=\"community\" class=\"card\">\n");
      out.write("                    <i class=\"fas fa-users\"></i><span>Community</span>\n");
      out.write("                </button>\n");
      out.write("\n");
      out.write("                <button type=\"submit\" name=\"action\" value=\"experts\" class=\"card\">\n");
      out.write("                    <i class=\"fas fa-user-md\"></i><span>Experts</span>\n");
      out.write("                </button>\n");
      out.write("            </div>\n");
      out.write("        </form>\n");
      out.write("    </div>\n");
      out.write("</body>\n");
      out.write("\n");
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
