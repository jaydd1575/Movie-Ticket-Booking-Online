<%@ page import="java.util.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Now Showing - Movie Ticket Booking</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">

    <style>
        body {
            background-color: #f8f9fa;
            font-family: 'Poppins', sans-serif;
        }
        .movie-card {
            border: none;
            border-radius: 15px;
            overflow: hidden;
            box-shadow: 0 4px 10px rgba(0,0,0,0.1);
            transition: transform 0.2s ease;
        }
        .movie-card:hover {
            transform: scale(1.03);
        }
        .movie-poster {
            height: 350px;
            object-fit: cover;
            width: 100%;
        }
        .movie-info {
            padding: 15px;
        }
        .navbar-brand {
            font-weight: bold;
        }
    </style>
</head>
<body>

<!-- Navbar -->
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container-fluid">
        <a class="navbar-brand" href="#">🎬 Movie Booking</a>
        <div class="d-flex">
            <a href="LogoutServlet" class="btn btn-outline-light btn-sm">Logout</a>
        </div>
    </div>
</nav>

<div class="container my-4">
    <h2 class="text-center mb-4">Now Showing</h2>

    <div class="row g-4">
        <%
            List<Map<String,Object>> movies = (List<Map<String,Object>>)request.getAttribute("movies");
            if (movies != null && !movies.isEmpty()) {
                for (Map<String,Object> m : movies) {
                    String title = (String)m.get("title");
                    String genre = (String)m.get("genre");
                    String showTime = String.valueOf(m.get("show_time"));
                    String price = String.valueOf(m.get("price"));
                    String imagePath = (String)m.get("image");
        %>
        <div class="col-md-3 col-sm-6">
            <div class="card movie-card">
                <img src="<%=imagePath%>" alt="<%=title%>" class="movie-poster">
                <div class="movie-info">
                    <h5 class="card-title"><%=title%></h5>
                    <p class="text-muted mb-1">Genre: <%=genre%></p>
                    <p class="mb-1">Show Time: <%=showTime%></p>
                    <p class="fw-bold text-success">₹ <%=price%></p>
                    <form action="SeatSelectServlet" method="post">
                        <input type="hidden" name="movieTitle" value="<%=title%>">
                        <button type="submit" class="btn btn-primary w-100">Book Now</button>
                    </form>
                </div>
            </div>
        </div>
        <%
                }
            } else {
        %>
        <div class="text-center text-danger">No movies available at the moment.</div>
        <% } %>
    </div>
</div>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/js/bootstrap.bundle.min.js"></script>
</body>
</html>
