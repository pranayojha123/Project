package org.apache.jsp;

import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.*;
import java.sql.*;
import db.DB;

public final class ProfileSetup_jsp extends org.apache.jasper.runtime.HttpJspBase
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
      out.write("    ");
  try {
            Statement st = DB.statement();
            HttpSession s = request.getSession(true);
            String email = (String) s.getAttribute("email");
            if(email==null){response.sendRedirect("Login.html");return;} 

     
      out.write("\n");
      out.write("    <meta charset=\"UTF-8\"/>\n");
      out.write("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\"/>\n");
      out.write("    <title>User Profile Setup</title>\n");
      out.write("    <style>\n");
      out.write("        body {\n");
      out.write("            font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;\n");
      out.write("            background-color: #f5f7fa;\n");
      out.write("            background-image: url(https://img.freepik.com/premium-photo/woman-practice-yoga-template-white-green-namaste-copy-space_759575-11182.jpg?w=1480);\n");
      out.write("            margin: 0;\n");
      out.write("            padding: 0;\n");
      out.write("            display: flex;\n");
      out.write("            justify-content: center;\n");
      out.write("            align-items: center;\n");
      out.write("            min-height: 100vh;\n");
      out.write("            background-repeat: no-repeat;\n");
      out.write("            background-size: cover;\n");
      out.write("            background-attachment: fixed;\n");
      out.write("            backdrop-filter: blur(1px);\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .container {\n");
      out.write("            border-radius: 12px;\n");
      out.write("            box-shadow: 0 4px 15px #7fb69657;\n");
      out.write("            max-width: 600px;\n");
      out.write("            width: 100%;\n");
      out.write("            padding: 30px;\n");
      out.write("            margin-top: 50px;\n");
      out.write("            backdrop-filter: blur(3px);\n");
      out.write("            background-attachment: fixed;\n");
      out.write("            transition: 0.8s;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .container:hover {\n");
      out.write("            box-shadow: 0 4px 15px #7fb69657,\n");
      out.write("                        0 4px 15px #7fb69657,\n");
      out.write("                        0 4px 15px #7fb69657,\n");
      out.write("                        0 4px 15px #7fb69657,\n");
      out.write("                        0 4px 15px #7fb69657,\n");
      out.write("                        0 4px 15px #7fb69657,\n");
      out.write("                        0 4px 15px #7fb69657,\n");
      out.write("                        0 4px 15px #7fb69657;\n");
      out.write("            transition: 0.8s;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        h2 {\n");
      out.write("            text-align: center;\n");
      out.write("            color: #1d601f;\n");
      out.write("            margin-bottom: 20px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        label {\n");
      out.write("            display: block;\n");
      out.write("            margin-bottom: 6px;\n");
      out.write("            font-weight: 500;\n");
      out.write("            color: #94b58f;\n");
      out.write("            transition: 0.8s;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        input[type=\"text\"],\n");
      out.write("        input[type=\"email\"],\n");
      out.write("        input[type=\"number\"],\n");
      out.write("        input[type=\"date\"],\n");
      out.write("        select {\n");
      out.write("            width: 90%;\n");
      out.write("            padding: 12px;\n");
      out.write("            margin-bottom: 15px;\n");
      out.write("            border-radius: 8px;\n");
      out.write("            font-size: 1em;\n");
      out.write("            background-color: #7fb69657;\n");
      out.write("            color: rgb(21, 21, 21);\n");
      out.write("            outline: none;\n");
      out.write("            border: none;\n");
      out.write("            transition: 0.8s;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        input:focus,\n");
      out.write("        select:focus {\n");
      out.write("            outline: none;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .radio-group {\n");
      out.write("            display: flex;\n");
      out.write("            flex-wrap: wrap;\n");
      out.write("            gap: 20px;\n");
      out.write("            margin-bottom: 15px;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .radio-group label {\n");
      out.write("            display: flex;\n");
      out.write("            align-items: center;\n");
      out.write("            gap: 8px;\n");
      out.write("            cursor: pointer;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .submit-btn {\n");
      out.write("            background-color: #1d601f;\n");
      out.write("            color: white;\n");
      out.write("            font-weight: bold;\n");
      out.write("            padding: 14px;\n");
      out.write("            width: 25%;\n");
      out.write("            text-align: center;\n");
      out.write("            margin-left: 30%;\n");
      out.write("            border: none;\n");
      out.write("            border-radius: 8px;\n");
      out.write("            cursor: pointer;\n");
      out.write("            font-size: 1em;\n");
      out.write("            transition: background-color 0.3s;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        .submit-btn:hover {\n");
      out.write("            background-color: #2f8133;\n");
      out.write("        }\n");
      out.write("\n");
      out.write("        @media (max-width: 600px) {\n");
      out.write("            .radio-group {\n");
      out.write("                flex-direction: column;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            .container {\n");
      out.write("                padding: 0;\n");
      out.write("                background-color: white;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            input {\n");
      out.write("                height: 20px;\n");
      out.write("            }\n");
      out.write("\n");
      out.write("            body {\n");
      out.write("                color: white;\n");
      out.write("            }\n");
      out.write("        }\n");
      out.write("    </style>\n");
      out.write("</head>\n");
      out.write("<body>\n");
      out.write("    ");

       
            ResultSet rs = st.executeQuery(
                "SELECT full_name, age, gender FROM user_profile WHERE email='" + email + "'"
            );

            if (rs.next()) {
                String name = rs.getString(1);
                String age = rs.getString(2);
                String gende = rs.getString(3);
    
      out.write("\n");
      out.write("\n");
      out.write("    <div class=\"Parent-Div\">\n");
      out.write("        <div class=\"container\">\n");
      out.write("            <h2>User Profile Setup</h2>\n");
      out.write("            <form>\n");
      out.write("                <label for=\"fullname\">Full Name</label>\n");
      out.write("                <input type=\"text\" id=\"fullname\" name=\"fullname\" value=\"");
      out.print( name );
      out.write("\" readonly>\n");
      out.write("\n");
      out.write("                <label for=\"email\">Email</label>\n");
      out.write("                <input type=\"text\" id=\"email\" name=\"email\" value=\"");
      out.print( email );
      out.write("\" readonly>\n");
      out.write("\n");
      out.write("                <label for=\"phoneno\">Phone</label>\n");
      out.write("                <input type=\"text\" id=\"phone\" name=\"phone\" placeholder=\"Enter phone number\">\n");
      out.write("\n");
      out.write("                <label for=\"dob\">Age</label>\n");
      out.write("                <input type=\"text\" name=\"dob\" value=\"");
      out.print( age );
      out.write("\" readonly>\n");
      out.write("\n");
      out.write("                <label for=\"dob\">Date of Birth</label>\n");
      out.write("                <input type=\"date\" id=\"dob\" name=\"dob\">\n");
      out.write("\n");
      out.write("                <label>Gender</label>\n");
      out.write("                <div class=\"radio-group\" readonly>\n");
      out.write("                    <label><input type=\"radio\" name=\"gender\" value=\"Male\" ");
      out.print( "Male".equals(gende)?"checked":"" );
      out.write("> Male</label>\n");
      out.write("                    <label><input type=\"radio\" name=\"gender\" value=\"Female\" ");
      out.print( "Female".equals(gende)?"checked":"" );
      out.write("> Female</label>\n");
      out.write("                    <label><input type=\"radio\" name=\"gender\" value=\"Other\" ");
      out.print( "Other".equals(gende)?"checked":"" );
      out.write("> Other</label>\n");
      out.write("                </div>\n");
      out.write("\n");
      out.write("                <label for=\"height\">Height (cm)</label>\n");
      out.write("                <input type=\"number\" id=\"height\" name=\"height\" placeholder=\"E.g., 170\">\n");
      out.write("\n");
      out.write("                <label for=\"weight\">Weight (kg)</label>\n");
      out.write("                <input type=\"number\" id=\"weight\" name=\"weight\" placeholder=\"E.g., 65\">\n");
      out.write("\n");
      out.write("                <label for=\"bmi\">Body Mass Index (BMI)</label>\n");
      out.write("                <input type=\"text\" id=\"bmi\" name=\"bmi\" placeholder=\"BMI can be calculated\">\n");
      out.write("\n");
      out.write("                <label for=\"activity-level\">Activity Level</label>\n");
      out.write("                <select id=\"activity-level\" name=\"activity-level\">\n");
      out.write("                    <option value=\"Sedentary\">Sedentary</option>\n");
      out.write("                    <option value=\"Moderate\">Moderate</option>\n");
      out.write("                    <option value=\"Active\">Active</option>\n");
      out.write("                </select>\n");
      out.write("\n");
      out.write("                <label for=\"medical-conditions\">Known Medical Conditions</label>\n");
      out.write("                <input type=\"text\" id=\"medical-conditions\" name=\"medical-conditions\" placeholder=\"E.g., Diabetes\">\n");
      out.write("\n");
      out.write("                <label for=\"allergies\">Allergies</label>\n");
      out.write("                <input type=\"text\" id=\"allergies\" name=\"allergies\" placeholder=\"E.g., Pollen, Nuts\">\n");
      out.write("\n");
      out.write("                <label for=\"fitness-goals\">Fitness Goals</label>\n");
      out.write("                <input type=\"text\" id=\"fitness-goals\" name=\"fitness-goals\" placeholder=\"E.g., Build muscle\">\n");
      out.write("\n");
      out.write("                <label>Fitness Goal Type</label>\n");
      out.write("                <div class=\"radio-group\">\n");
      out.write("                    <label><input type=\"radio\" name=\"fitness-goal-type\" value=\"Weight loss\"> Weight loss</label>\n");
      out.write("                    <label><input type=\"radio\" name=\"fitness-goal-type\" value=\"Muscle gain\"> Muscle gain</label>\n");
      out.write("                    <label><input type=\"radio\" name=\"fitness-goal-type\" value=\"General fitness\"> General fitness</label>\n");
      out.write("                    <label><input type=\"radio\" name=\"fitness-goal-type\" value=\"Mental wellness\"> Mental wellness</label>\n");
      out.write("                </div>\n");
      out.write("\n");
      out.write("                <button type=\"submit\" class=\"submit-btn\">Submit</button>\n");
      out.write("            </form>\n");
      out.write("        </div>\n");
      out.write("    </div>\n");
      out.write("\n");
      out.write("    ");

            }
        } catch (Exception e) {
            System.out.println(e);
        }
    
      out.write("\n");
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
