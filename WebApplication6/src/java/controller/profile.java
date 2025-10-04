package controller;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.*;
import db.DB;
import java.sql.*;

public class profile extends HttpServlet {

    
     public void doGet(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        response.sendRedirect("Login.html");
    }

    
    public void doPost(HttpServletRequest request, HttpServletResponse response)
            throws IOException, ServletException {
        try (Connection cn = DB.connection()) {

            PreparedStatement p = cn.prepareStatement(
                "UPDATE user_profile SET height=?, weight=?, bmi=?, activity_level=?, " +
                "medical_conditions=?, allergies=?, fitness_goals=? WHERE email=?"
            );

            HttpSession s = request.getSession(true);
            if (s == null || s.getAttribute("email") == null) {
                response.sendRedirect("Login.html");
                return;
            }

            p.setString(1, request.getParameter("height"));
            p.setString(2, request.getParameter("weight"));
            p.setString(3, request.getParameter("bmi"));
            p.setString(4, request.getParameter("activity-level"));
            p.setString(5, request.getParameter("medical-conditions"));
            p.setString(6, request.getParameter("allergies")); 
            p.setString(7, request.getParameter("fitness-goals"));
            p.setString(8, (String) s.getAttribute("email"));

            p.executeUpdate();
            response.sendRedirect("Update.html");

        } catch (Exception e) {
            
        }
    }
}
