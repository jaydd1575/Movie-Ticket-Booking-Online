<%-- 
    Document   : seats
    Created on : 10 Nov 2025, 11:30:35?pm
    Author     : jde76
--%>

<%@ page import="java.sql.*" %>
<!DOCTYPE html>
<html>
<head><title>Select Seats</title></head>
<body>
<h2>Book Tickets</h2>
<form action="book" method="post">
<input type="hidden" name="showId" value="<%=request.getAttribute("showId")%>">
Seats: <input type="number" name="seats" min="1" required><br>
<button type="submit">Confirm Booking</button>
</form>
</body>
</html>

