package com.tap.dao;

import java.util.List;

import com.tap.model.Orders;




public interface OrdersDAO {
	
	int addOrders(Orders orders);
	
	Orders getOrders(int ordersId);
	void updateOrders(Orders orders);
	void deleteOrders(int ordersId);
	
	List<Orders>getAllUsers();

}
