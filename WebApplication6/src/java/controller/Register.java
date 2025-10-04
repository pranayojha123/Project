package controller;

import db.DB;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import java.sql.*;

public class Register extends HttpServlet {

    
    public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.sendRedirect("Register.html");
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String name = request.getParameter("name");
        String age=request.getParameter("age");
        String password = request.getParameter("password");
        String gender = request.getParameter("gender");

        try  {
            Connection cn = DB.connection();
           
            PreparedStatement check = cn.prepareStatement("SELECT * FROM info WHERE emailid = ?");
            check.setString(1, email);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
               
                response.sendRedirect("Login.html");
            } else {
              
                PreparedStatement p = cn.prepareStatement(
                    "INSERT INTO info (name, emailid, password, age, gender) VALUES (?,?,?,?,?)"
                );
                p.setString(1, name);
                p.setString(2, email);
                p.setString(3, password);
                p.setString(4, age);
                p.setString(5, gender);
                p.executeUpdate();

                PreparedStatement p1 = cn.prepareStatement(
                    "INSERT INTO user_profile (email,full_name, age, gender) VALUES (?,?,?,?)"
                );
                p1.setString(1, email);
                p1.setString(2, name);
                p1.setString(3, age);
                p1.setString(4, gender);
                p1.executeUpdate();
                
                
             
                
                HttpSession session = request.getSession(true);
                session.setAttribute("email", email);

                response.sendRedirect("Dashboard.jsp");
            }
        } catch (Exception e) {
           
           response.getWriter().println("Registration failed: " + e.getMessage());
        }
    }
}
