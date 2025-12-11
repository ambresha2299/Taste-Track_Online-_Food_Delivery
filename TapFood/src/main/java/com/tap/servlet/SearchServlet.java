package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.daoImpl.RestaurantDAOImpl;
import com.tap.model.Restaurant;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/search")
public class SearchServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String keyword = req.getParameter("keyword");

        RestaurantDAOImpl dao = new RestaurantDAOImpl();
        List<Restaurant> list = dao.searchRestaurants(keyword);

        req.setAttribute("restaurants", list);

        req.getRequestDispatcher("home.jsp").forward(req, resp);
    }
}
