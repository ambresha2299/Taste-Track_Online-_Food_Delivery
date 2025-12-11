<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.tap.model.Restaurant" %>

<!DOCTYPE html>
<html>
<head>
    <title>Restaurant Home</title>
    <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">

    <!-- 🔥 Custom Zomato Style -->
   <style>
    body {
        background-color: #f8f9fa;
        font-family: 'Poppins', sans-serif;
    }

    /* Remove underline + black text */
    .restaurant-card a {
        text-decoration: none !important;
        color: black !important;
        display: block;
    }

    /* NAVBAR */
    .navbar { background: #ff4d4d; }
    .navbar-brand { font-weight: bold; font-size: 28px; }
    .nav-link { font-weight: 500; }

    /* CARD HOVER EFFECT */
    .restaurant-card { border-radius: 15px; overflow: hidden; transition: 0.3s ease-in-out; }
    .restaurant-card:hover { transform: translateY(-5px); box-shadow: 0 10px 25px rgba(0,0,0,0.3); }
    
    .restaurant-img {
    width: 100%;
    height: 250px;
    object-fit: cover;  /* prevent image stretching */
    border-top-left-radius: 10px;
    border-top-right-radius: 10px;
}
.btn-search {
    background-color: white;
    color: #ff5757;
    font-weight: 600;
    border-radius: 8px;
    padding: 6px 18px;
    border: none;
}

.btn-search:hover {
    background-color: #ffe6e6;
    color: #ff0000;
}
/* WELCOME BANNER STYLING */
.welcome-banner {
    background: linear-gradient(90deg, #ff4d4d, #ff7676);
    color: white;
    text-align: center;
    padding: 40px 20px;
    border-radius: 0 0 20px 20px;
    margin-bottom: 30px;
    margin-top:20px; 
}

.welcome-banner h1 {
    font-size: 42px;
    font-weight: 800;
    margin: 0;
    letter-spacing: 1px;
}

.welcome-banner h1 span {
    color: #ffe6e6;   /* light color highlight */
}

.welcome-banner p {
    margin-top: 10px;
    font-size: 18px;
    font-weight: 500;
    opacity: 0.9;
}


/* FOOTER */
footer {
    background-color: #ff4d4d;  /* Zomato red */
    color: white;
    text-align: center;
    padding: 15px 0;
    font-weight: 500;
    margin-top: 40px;
}

</style>
   
<body>

<!-- NAVBAR -->
<nav class="navbar navbar-expand-lg" style="background-color: #ff5757;">
    <div class="container-fluid">

        <!-- LEFT SIDE: BRAND + HOME -->
        <a class="navbar-brand fw-bold text-white fs-3" href="home">TasteTrack</a>

        <ul class="navbar-nav ms-3">
            <li class="nav-item">
                <a class="nav-link text-white fw-semibold" href="home">Home</a>
            </li>
        </ul>

        <!-- MOBILE TOGGLER -->
        <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#navbarNav">
            <span class="navbar-toggler-icon"></span>
        </button>

        <div class="collapse navbar-collapse" id="navbarNav">

            <!-- CENTER SEARCH BAR -->
            <form class="d-flex mx-auto" action="search" method="get" style="width: 450px;">
                <input class="form-control me-2 rounded-3"
                       type="search"
                       name="keyword"
                       placeholder="Search restaurants..." />

                <button class="btn btn-search" type="submit">Search</button>
            </form>

            <!-- RIGHT SIDE BUTTONS (Always visible) -->
            <ul class="navbar-nav ms-auto">

                <li class="nav-item me-2">
                    <a class="btn btn-light" href="user_login.jsp">Login</a>
                </li>

                <li class="nav-item me-2">
                    <a class="btn btn-outline-light" href="user_register.jsp">Signup</a>
                </li>

					<li class="nav-item"><a class="btn btn-dark" href="logout">Logout</a>
					</li>


				</ul>

        </div>
    </div>
</nav>

<!-- WELCOME SECTION -->
<div class="welcome-banner">
    <h1>Welcome to <span>TasteTrack</span></h1>
    <p>Your favorite restaurants, delivered fast & fresh 🍽️</p>
</div>



<!-- MAIN CONTENT -->
<div class="container mt-4">
    <h2 class="text-center fw-bold mb-4">Popular Restaurants</h2>
    <div class="row">

        <%
        List<Restaurant> restaurants=(List<Restaurant>)request.getAttribute("restaurants");
        for (Restaurant r : restaurants)
        {
        %>
         <div class="col-md-4 mb-4">
    <div class="card restaurant-card shadow-lg">
       <a href="menu?restaurantId=<%=r.getRestaurantId()%>">
    <img src="${pageContext.request.contextPath}/<%= r.getImagePath() %>" class="restaurant-img">


           
        <div class="card-body">
            <h4 class="card-title fw-bold"><%= r.getName() %></h4>
            <p class="text-muted"><%= r.getAddress() %></p>

            <!-- ⭐ Direct Star Rating -->
            <p class="rating">⭐ <%= r.getRating() %></p>

            <p><b>Cuisine:</b> <%= r.getCuisineType() %></p>
            <p><b>ETA:</b> <%= r.getEta() %> mins</p>
        </div></a>
    </div>
</div>
         
           
        <%
        }
        %>
            

    </div>
</div>

<!-- FOOTER -->
<footer>
    <p>© 2025 Food Delivery System | Designed Like Zomato ❤️</p>
</footer>

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>

</body>
</html>