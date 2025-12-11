package com.tap.servlet;

import java.io.IOException;

import com.tap.dao.MenuDAO;
import com.tap.daoImpl.MenuDAOImpl;
import com.tap.model.Cart;
import com.tap.model.CartItem;
import com.tap.model.Menu;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/cart")
public class CartServlet extends HttpServlet {
	
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		HttpSession session=req.getSession();
		Cart cart=(Cart)session.getAttribute("cart");
		
		int newRestaurant=Integer.parseInt(req.getParameter("restaurantId"));
		Integer currentRestaurant=(Integer)session.getAttribute("restaurantId");
		
		if(cart==null || currentRestaurant==null || newRestaurant != currentRestaurant )
		{
			cart=new Cart();
			session.setAttribute("cart", cart);
			session.setAttribute("restaurantId", newRestaurant);
		}
		
		String action=req.getParameter("action");
		
		if(action.equals("add"))
		{
			addIItemToCart(req, cart);
		}
		else if(action.equals("update"))
		{
			updateCartItem(req, cart);
		}
		else if(action.equals("remove"))
		{
			removeItemFromCart(req, cart);
		}
		resp.sendRedirect("cart.jsp");
		
	}
	
	private void  addIItemToCart(HttpServletRequest req, Cart cart){
		
		int itemId=Integer.parseInt(req.getParameter("itemId"));
		int quantity=Integer.parseInt(req.getParameter("quantity"));
		
		MenuDAO menuDAO=new MenuDAOImpl();
		Menu menuItem=menuDAO.getMenu(itemId);
		
		System.out.println("The menun in Cart Servlet"+menuItem);
		
		if(menuItem != null)
		{
			CartItem item=new CartItem(
					menuItem.getMenuId(),
					menuItem.getRestaurantId(),
					menuItem.getName(),
					menuItem.getPrice(),
					quantity);
			cart.addItem(item);
			
		}
	}
	
	private void  updateCartItem(HttpServletRequest req, Cart cart){
		
		int itemId=Integer.parseInt(req.getParameter("itemId"));
		int quantity=Integer.parseInt(req.getParameter("quantity"));
		cart.updateItem(itemId, quantity);

	}
	private void  removeItemFromCart(HttpServletRequest req, Cart cart){
		
		String idParam=req.getParameter("itemId");
		if(idParam==null) return;
		int itemId = Integer.parseInt(idParam);
		cart.removeItem(itemId);

	}

}
