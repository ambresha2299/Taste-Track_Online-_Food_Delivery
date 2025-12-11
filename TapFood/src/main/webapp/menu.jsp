<%@ page language="java" contentType="text/html; charset=UTF-8" 
    import="java.util.List, com.tap.model.Menu" %>

<!DOCTYPE html>
<html>
<head>
    <title>Restaurant Menu</title>
    <link rel="stylesheet" 
          href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
    <link href="https://fonts.googleapis.com/css2?family=Poppins:wght@400;600;700&display=swap" rel="stylesheet">

    <style>
        body {
            background: #f0f2f5;
            font-family: 'Poppins', sans-serif;
        }

        h2 {
            font-weight: 700;
            margin-bottom: 30px;
            color: #333;
        }

        .menu-card {
            border-radius: 15px;
            overflow: hidden;
            transition: transform 0.3s, box-shadow 0.3s;
        }

        .menu-card:hover {
            transform: translateY(-8px);
            box-shadow: 0 15px 35px rgba(0, 0, 0, 0.2);
        }

        .menu-card img {
            height: 200px;
            width: 100%;
            object-fit: cover;
        }

        .card-body {
            padding: 1.2rem;
        }

        .card-title {
            font-size: 1.3rem;
            font-weight: 600;
            color: #222;
        }

        .card-text {
            font-size: 0.95rem;
            color: #555;
            margin-bottom: 10px;
        }

        .price {
            font-weight: 700;
            font-size: 1.1rem;
            color: #e63946;
        }

        .btn-cart {
            width: 100%;
            background: linear-gradient(90deg, #ff7f50, #ff4500);
            border: none;
            color: white;
            font-weight: 600;
            transition: background 0.3s;
        }

        .btn-cart:hover {
            background: linear-gradient(90deg, #ff4500, #ff7f50);
        }

        .ribbon {
            width: 80px;
            height: 80px;
            overflow: hidden;
            position: absolute;
            top: -5px;
            right: -5px;
        }

        .ribbon span {
            position: absolute;
            display: block;
            width: 120px;
            padding: 10px 0;
            background-color: #e63946;
            color: #fff;
            text-align: center;
            font-size: 0.75rem;
            font-weight: 600;
            transform: rotate(45deg);
            top: 15px;
            right: -25px;
            box-shadow: 0 2px 6px rgba(0,0,0,0.2);
        }

        .back-home {
            margin-top: 30px;
        }

    </style>
</head>
<body>

<div class="container mt-5">
    <h2 class="text-center">Our Delicious Menu</h2>

    <div class="row g-4">

        <%
            List<Menu> menus = (List<Menu>) request.getAttribute("menus");
            if (menus != null && !menus.isEmpty()) {
                for (Menu m : menus) {
        %>
        <div class="col-md-4 position-relative">
            <!-- Optional Ribbon for Special Menu -->
            <%-- <div class="ribbon"><span>Special</span></div> --%>

            <div class="card menu-card shadow-sm">
                <img src="<%= m.getImagePath() %>" class="card-img-top" alt="Food Image">

                <div class="card-body">
                    <h5 class="card-title"><%= m.getName() %></h5>
                    <p class="card-text"><%= m.getDescription() %></p>
                    <p class="price">₹ <%= m.getPrice() %></p>

                    <form action="cart" method="post">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="itemId" value="<%= m.getMenuId() %>">
                        <input type="hidden" name="restaurantId" value="<%= m.getRestaurantId() %>">
                        <input type="hidden" name="quantity" value="1">

                        <button type="submit" class="btn btn-cart">
                            🛒 Add to Cart
                        </button>
                    </form>
                </div>
            </div>
        </div>
        <%
                }
            } else {
        %>
            <p class="text-center text-danger mt-4">No menu available</p>
        <%
            }
        %>

    </div>

    <div class="text-center back-home">
        <a href="home" class="btn btn-dark btn-lg">🏠 Back to Home</a>
    </div>

</div>

</body>
</html>