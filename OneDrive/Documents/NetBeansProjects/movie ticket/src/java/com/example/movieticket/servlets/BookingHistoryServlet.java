/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.example.movieticket.servlets;

import com.example.movieticket.utils.DBUtil;
import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;




public class BookingHistoryServlet extends HttpServlet {

   
     protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int userId = (int) request.getSession().getAttribute("userId");
        List<Map<String, Object>> bookings = new ArrayList<>();

        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT b.id, m.title, b.show_time, b.seat_number, b.price, b.booking_date " +
                "FROM bookings b JOIN movies m ON b.movie_id = m.id WHERE b.user_id=?");
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> book = new HashMap<>();
                book.put("title", rs.getString("title"));
                book.put("show_time", rs.getString("show_time"));
                book.put("seat_number", rs.getString("seat_number"));
                book.put("price", rs.getDouble("price"));
                book.put("booking_date", rs.getTimestamp("booking_date"));
                bookings.add(book);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("bookings", bookings);
        RequestDispatcher rd = request.getRequestDispatcher("mybookings.jsp");
        rd.forward(request, response);
    }
}