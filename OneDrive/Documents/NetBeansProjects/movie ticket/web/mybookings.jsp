<%-- 
    Document   : mybookings
    Created on : 10 Nov 2025, 11:32:55?pm
    Author     : jde76
--%>

<%@ page import="java.util.*" %>
<h2>My Bookings</h2>
<table border="1">
<tr><th>Movie</th><th>Show Time</th><th>Seat</th><th>Price</th><th>Date</th></tr>
<%
    List<Map<String,Object>> bookings = (List<Map<String,Object>>) request.getAttribute("bookings");
    for (Map<String,Object> b : bookings) {
%>
<tr>
<td><%= b.get("title") %></td>
<td><%= b.get("show_time") %></td>
<td><%= b.get("seat_number") %></td>
<td><%= b.get("price") %></td>
<td><%= b.get("booking_date") %></td>
</tr>
<% } %>
</table>
<a href="MovieListServlet">Back to Movies</a> |
<a href="LogoutServlet">Logout</a>


