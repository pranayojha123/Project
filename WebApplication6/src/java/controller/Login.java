package controller;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.sql.*;
import javax.servlet.http.HttpSession;
import db.DB;

public class Login extends HttpServlet {
 public void doGet(HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException
 {response.sendRedirect("Login.html");}
 
 public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException, ServletException
 {
    
     String emailid = request.getParameter("email");
        String password = request.getParameter("password");

        String query = "SELECT * FROM info WHERE emailid = ? AND password = ?";

        try {Connection con = DB.connection();
             PreparedStatement ps = con.prepareStatement(query);

            ps.setString(1, emailid);
            ps.setString(2, password);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // user exists
                HttpSession session = request.getSession(true);
                session.setAttribute("email", emailid);

                System.out.println("Login successful: " + emailid + " SessionID=" + session.getId());
                response.sendRedirect("Dashboard.jsp");
            } else {
                // invalid credentials
                response.sendRedirect("Register.html");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("error.jsp");
        }
 }
  
}
