package controller;

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import db.DB;
import java.sql.*;

public class bmi extends HttpServlet {

  public void doPost(HttpServletRequest request,HttpServletResponse response) throws ServletException,IOException
  {
      HttpSession s=request.getSession(true);
      String email=(String)s.getAttribute("email");
      String weight = request.getParameter("weight");
      String heartRate = request.getParameter("heartRate");
      String steps = request.getParameter("steps");
      String systolic = request.getParameter("systolic");
      String diastolic = request.getParameter("diastolic");
      String oxygen = request.getParameter("oxygen");
      String sleep = request.getParameter("sleep");
      String calories = request.getParameter("calories");
      String temperature = request.getParameter("temperature");
      String hydration = request.getParameter("hydration");
      String respiration = request.getParameter("respiration");
      Connection cn=DB.connection();
      PreparedStatement ps = null;
      try{
             String sql = "INSERT INTO health_metrics " +
                    "(email, record_date, weight_kg, heart_rate_bpm, steps, systolic_mmHg, diastolic_mmHg, oxygen_spo2, " +
                    "sleep_hours, calories_kcal, temperature_c, hydration_l, respiration_bpm) " +
                    "VALUES (?, CURRENT_TIMESTAMP, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";
            ps = cn.prepareStatement(sql); 
            ps.setString(1, email);
            ps.setBigDecimal(2, weight != null && !weight.isEmpty() ? new java.math.BigDecimal(weight) : null);
            ps.setInt(3, heartRate != null && !heartRate.isEmpty() ? Integer.parseInt(heartRate) : 0);
            ps.setInt(4, steps != null && !steps.isEmpty() ? Integer.parseInt(steps) : 0);
            ps.setInt(5, systolic != null && !systolic.isEmpty() ? Integer.parseInt(systolic) : 0);
            ps.setInt(6, diastolic != null && !diastolic.isEmpty() ? Integer.parseInt(diastolic) : 0);
            ps.setInt(7, oxygen != null && !oxygen.isEmpty() ? Integer.parseInt(oxygen) : 0);
            ps.setBigDecimal(8, sleep != null && !sleep.isEmpty() ? new java.math.BigDecimal(sleep) : null);
            ps.setInt(9, calories != null && !calories.isEmpty() ? Integer.parseInt(calories) : 0);
            ps.setBigDecimal(10, temperature != null && !temperature.isEmpty() ? new java.math.BigDecimal(temperature) : null);
            ps.setBigDecimal(11, hydration != null && !hydration.isEmpty() ? new java.math.BigDecimal(hydration) : null);
            ps.setInt(12, respiration != null && !respiration.isEmpty() ? Integer.parseInt(respiration) : 0);

            ps.executeUpdate();
            response.sendRedirect("Dashboard.jsp");
      }
      catch(Exception e)
      {}
  }

}
