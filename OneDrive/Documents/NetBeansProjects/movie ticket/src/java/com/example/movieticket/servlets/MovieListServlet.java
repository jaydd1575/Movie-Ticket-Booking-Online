/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package com.example.movieticket.servlets;


import java.io.IOException;
import java.sql.*;
import java.util.*;
import javax.servlet.*;
import javax.servlet.http.*;

import com.example.movieticket.utils.DBUtil;



public class MovieListServlet extends HttpServlet {

    
  protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Map<String, Object>> movies = new ArrayList<>();

        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT * FROM movies");
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Map<String, Object> movie = new HashMap<>();
                movie.put("id", rs.getInt("id"));
                movie.put("title", rs.getString("title"));
                movie.put("genre", rs.getString("genre"));
                movie.put("show_time", rs.getString("show_time"));
                movie.put("price", rs.getDouble("price"));
                movies.add(movie);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        request.setAttribute("movies", movies);
        RequestDispatcher rd = request.getRequestDispatcher("movies.jsp");
        rd.forward(request, response);
    }
}
    

