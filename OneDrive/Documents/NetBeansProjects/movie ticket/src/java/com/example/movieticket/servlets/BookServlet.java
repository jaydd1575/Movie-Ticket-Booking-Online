/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.example.movieticket.servlets;


import com.example.movieticket.utils.DBUtil;
import java.io.IOException;
import java.sql.*;
import javax.servlet.*;
import javax.servlet.http.*;


public class BookServlet extends HttpServlet {

   
  protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = (int) request.getSession().getAttribute("userId");
        int movieId = Integer.parseInt(request.getParameter("movieId"));
        String seat = request.getParameter("seat");
        String showTime = request.getParameter("show_time");
        double price = Double.parseDouble(request.getParameter("price"));

        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO bookings (user_id, movie_id, show_time, seat_number, price) VALUES (?,?,?,?,?)");
            ps.setInt(1, userId);
            ps.setInt(2, movieId);
            ps.setString(3, showTime);
            ps.setString(4, seat);
            ps.setDouble(5, price);
            ps.executeUpdate();

            RequestDispatcher rd = request.getRequestDispatcher("booking_success.jsp");
            rd.forward(request, response);
        } catch (SQLException e) {
            e.printStackTrace();
            response.getWriter().println("Database error: " + e.getMessage());
        }
    }
}
   


