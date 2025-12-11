package com.tap.servlet;

import java.io.IOException;
import java.sql.Date;

import com.tap.daoImpl.UserDAOImpl;
import com.tap.model.User;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class UserRegisterServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String name = req.getParameter("name");
        String username = req.getParameter("username");
        String password = req.getParameter("password");
        String email = req.getParameter("email");
        String address = req.getParameter("address");
        String phone = req.getParameter("phone");

        User user = new User();
        user.setName(name);
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        user.setAddress(address);
        user.setPhone(phone);
        user.setRole("USER");
        user.setCreateDate(new Date(System.currentTimeMillis()));

        UserDAOImpl dao = new UserDAOImpl();
        int status = dao.addUser(user);

        if (status > 0) {
            resp.sendRedirect("user_login.jsp");
        } else {
            resp.getWriter().println("Registration Failed!");
        }
    }
}
