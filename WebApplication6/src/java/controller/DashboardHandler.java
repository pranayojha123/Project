package controller;
import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class DashboardHandler extends HttpServlet {
 
    public void doGet(HttpServletRequest request,HttpServletResponse response) throws IOException,ServletException
    {
        response.sendRedirect("Dashboard.jsp");
    }   
    public void doPost(HttpServletRequest request,HttpServletResponse response) throws IOException,ServletException
    {
        String action = request.getParameter("action");

        if ("profile".equals(action)) {
            response.sendRedirect("ProfileSetup.jsp");
        } else if ("biometric".equals(action)) {
            response.sendRedirect("bmi.jsp");
        } else if ("ai".equals(action)) {
            response.sendRedirect("AI.jsp");
        } else if ("progress".equals(action)) {
            response.sendRedirect("p.html");
        } else if ("community".equals(action)) {
            response.sendRedirect("community.jsp");
        } else if ("experts".equals(action)) {
            response.sendRedirect("index.html");
        } 
        else {
        response.sendRedirect("Dashboard.jsp");}
    }
}
