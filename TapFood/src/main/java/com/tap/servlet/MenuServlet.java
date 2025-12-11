package com.tap.servlet;

import java.io.IOException;
import java.util.List;

import com.tap.daoImpl.MenuDAOImpl;
import com.tap.model.Menu;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


@WebServlet("/menu")
public class MenuServlet extends HttpServlet {

	@Override
	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		
		int rid=Integer.parseInt(req.getParameter("restaurantId"));
		 req.getSession().setAttribute("restaurantId", rid);
		
		MenuDAOImpl daoImpl=new MenuDAOImpl();
		
		List<Menu> menuList=daoImpl.getAllMenu(rid);
		
		req.setAttribute("menus", menuList);
		
		RequestDispatcher rd=req.getRequestDispatcher("menu.jsp");
		rd.forward(req, resp);
	}
}
