<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Collection" %>
<%@ page import="com.tap.model.Cart" %>
<%@ page import="com.tap.model.CartItem" %>

<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Your Cart</title>

    <style>
        body { font-family: Arial; background: #f6f6f6; padding: 20px; }
        .container { width: 50%; margin: auto; background: white; padding: 20px; border-radius: 10px; }
        .item { display: flex; justify-content: space-between; align-items: center; 
                border-bottom: 1px solid #ddd; padding: 15px 0; }
        .qty-box { display:flex; gap:10px; align-items:center; }
        .remove-btn { background:#dc3545; color:white; border:none; padding:6px 10px; border-radius:5px; cursor:pointer; }
        .btn-bottom { display: flex; justify-content: space-between; margin-top: 20px; }
        .btn-add { background:#007bff; color:white; padding:10px 20px; border-radius:5px; text-decoration:none; }
        .btn-checkout { background:#28a745; color:white; padding:10px 20px; border-radius:5px; text-decoration:none; }
    </style>
</head>
<body>

<div class="container">

    <h2>Your Cart</h2>

    <%
        Cart cart = (Cart) session.getAttribute("cart");

        if (cart == null || cart.getItems().isEmpty()) {
    %>
        <h3>Your cart is empty 🛒</h3>

    <% } else { 
            Collection<CartItem> items = cart.getItems().values();
            Integer restaurantId = (Integer) session.getAttribute("restaurantId");
        %>

        <% for (CartItem item : items) { %>
        <div class="item">

            <div>
                <strong><%= item.getName() %></strong><br>
                ₹ <%= item.getPrice() %>
            </div>

            <div class="qty-box">

                <!-- MINUS BUTTON -->
                <form action="cart" method="post">
                    <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                    <input type="hidden" name="quantity" value="<%= item.getQuantity() - 1 %>">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                    <button <% if(item.getQuantity() == 1) { %> disabled <% } %>>-</button>
                </form>

                <!-- CURRENT QUANTITY -->
                <strong><%= item.getQuantity() %></strong>

                <!-- PLUS BUTTON -->
                <form action="cart" method="post">
                    <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                    <input type="hidden" name="quantity" value="<%= item.getQuantity() + 1 %>">
                    <input type="hidden" name="action" value="update">
                    <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                    <button>+</button>
                </form>

                <!-- REMOVE BUTTON -->
                <form action="cart" method="post">
                    <input type="hidden" name="itemId" value="<%= item.getItemId() %>">
                    <input type="hidden" name="action" value="remove">
                    <input type="hidden" name="restaurantId" value="<%= restaurantId %>">
                    <button class="remove-btn">Remove</button>
                </form>

            </div>
        </div>
        <% } %>

        <!-- TOTAL PRICE -->
        <h3>Total: ₹ <%= cart.getTotalPrice() %></h3>

        <!-- BOTTOM BUTTONS -->
        <div class="btn-bottom">
            <a href="menu?restaurantId=<%= restaurantId %>" class="btn-add">➕ Add More Items</a>
            <a href="checkout.jsp" class="btn-checkout">✔ Proceed to Checkout</a>
        </div>

    <% } %>

</div>
</body>
</html>
