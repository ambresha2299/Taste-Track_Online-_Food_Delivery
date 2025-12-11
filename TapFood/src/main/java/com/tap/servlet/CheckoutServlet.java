package com.tap.servlet;

import java.io.IOException;
import java.sql.Timestamp;

import com.tap.daoImpl.OrderItemDAOImpl;
import com.tap.daoImpl.OrdersDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.OrderItem;
import com.tap.model.Orders;
import com.tap.model.User;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/checkout")
public class CheckoutServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Cart cart = (Cart) session.getAttribute("cart");
        Integer restaurantId = (Integer) session.getAttribute("restaurantId");
        User user = (User) session.getAttribute("user");

        if (user == null) {
            resp.sendRedirect("user_login.jsp");
            return;
        }

        if (cart != null && !cart.getItems().isEmpty()) {

            String paymentMethod = req.getParameter("paymentMethod");
            String address = req.getParameter("address");

            Orders orders = new Orders();
            orders.setUserId(user.getUserId());
            orders.setRestaurantId(restaurantId);
            orders.setOrderDate(new Timestamp(System.currentTimeMillis()));
            orders.setAddress(address);
            orders.setPaymentMode(paymentMethod);
            orders.setStatus("Pending");

            double totalAmount = 0;
            for (CartItem item : cart.getItems().values()) {
                totalAmount += item.getPrice() * item.getQuantity();
            }
            orders.setTotalAmount(totalAmount);

            
            OrdersDAOImpl ordersDAOImpl = new OrdersDAOImpl();
            int orderId = ordersDAOImpl.addOrders(orders);

            
            OrderItemDAOImpl orderItemDAOImpl = new OrderItemDAOImpl();
            for (CartItem item : cart.getItems().values()) {
                OrderItem orderItem = new OrderItem();
                orderItem.setOrderId(orderId);
                orderItem.setMenuId(item.getItemId());
                orderItem.setQuantity(item.getQuantity());
                orderItem.setSubTotal(item.getPrice() * item.getQuantity());
                orderItemDAOImpl.addOrderItem(orderItem);
            }

            session.removeAttribute("cart");
            resp.sendRedirect("orderssuccess.jsp");

        } else {
            resp.sendRedirect("cart.jsp");
        }
    }
}

