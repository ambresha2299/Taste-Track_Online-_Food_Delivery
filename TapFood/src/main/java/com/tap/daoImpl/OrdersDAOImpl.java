package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrdersDAO;
import com.tap.model.Orders;
import com.tap.utility.DBConnection;

public class OrdersDAOImpl implements OrdersDAO {

	private static final String INSERT_ORDERS_QUERY ="INSERT INTO orders (userid, restaurantid, orderDate, totalAmount, address, status, paymentMode) " + "VALUES (?, ?, ?, ?, ?, ?, ?)";
	private static final String GET_ORDERS_QUERY="SELECT * FROM `orders` WHERE `orderid`=?";
	private static final String UPDATE_ORDERS_QUERY="UPDATE `orders` SET `userid`=? ,`restaurantid`=?,  `orderDate`=?, `totalAmount`=?, `paymentMode`=?";
	private static final String DELETE_ORDERS_QUERY="DELETE FROM `orders` WHERE `orderid`=?";
	private static final String GET_ALL_ORDERS_QUERY="SELECT * FROM `orders`";
	
	@Override
	public int addOrders(Orders orders) {
		
		int ordersid=0;
		try (Connection connection = DBConnection.getConnection();
			     PreparedStatement ps = connection.prepareStatement(INSERT_ORDERS_QUERY, Statement.RETURN_GENERATED_KEYS)) {

			    ps.setInt(1, orders.getUserId());
			    ps.setInt(2, orders.getRestaurantId());
			    ps.setTimestamp(3, orders.getOrderDate());
			    ps.setDouble(4, orders.getTotalAmount());
			    ps.setString(5, orders.getAddress());   
			    ps.setString(6, orders.getStatus());     
			    ps.setString(7, orders.getPaymentMode()); 

			    ps.executeUpdate();

			    ResultSet rs = ps.getGeneratedKeys();
			    if (rs.next()) {
			        ordersid = rs.getInt(1);
			    }

			} catch (SQLException e) {
			    e.printStackTrace();
			}

		
		return ordersid;
	}

	@Override
	public Orders getOrders(int ordersId) {
		
		
		Orders orders=null;
		try(Connection connection =DBConnection.getConnection();
			PreparedStatement prepareStatement=connection.prepareStatement(GET_ORDERS_QUERY);) {
			
			
			prepareStatement.setInt(1, ordersId);
			
			ResultSet resultSet=prepareStatement.executeQuery();
			
			
			while(resultSet.next())
			{
				int id=resultSet.getInt("ordersid");
				int userid=resultSet.getInt("userid");
				int restaurantid=resultSet.getInt("restaurantid");
				Timestamp orderDate=resultSet.getTimestamp("orderDate");
				double totalAmount=resultSet.getDouble("totalAmount");
				String status=resultSet.getString("status");
				String address=resultSet.getString("address");
				String paymentMode=resultSet.getString("paymentMode");
				
				orders=new Orders(ordersId, userid, restaurantid, orderDate, totalAmount, address, status, paymentMode);
			}
			

			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
			return orders;
	}

	@Override
	public void updateOrders(Orders orders) {
		
		try(Connection connection =DBConnection.getConnection();
				PreparedStatement prepareStatement=connection.prepareStatement(UPDATE_ORDERS_QUERY);) {
				
				prepareStatement.setInt(1, orders.getUserId());
				prepareStatement.setInt(2, orders.getRestaurantId());
				prepareStatement.setTimestamp(3, orders.getOrderDate());
				prepareStatement.setDouble(4, orders.getTotalAmount());
				prepareStatement.setString(5, orders.getPaymentMode());
				
				int res=prepareStatement.executeUpdate();
				
				System.out.println(res);
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		
	}

	@Override
	public void deleteOrders(int ordersId) {
		
		try(Connection connection =DBConnection.getConnection();
				PreparedStatement prepareStatement=connection.prepareStatement(DELETE_ORDERS_QUERY);	) {
				
				prepareStatement.setInt(1, ordersId);
				
				prepareStatement.executeUpdate();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		
	}

	@Override
	public List<Orders> getAllUsers() {
		
		ArrayList<Orders>ordersList=new ArrayList<Orders>();
		
		try (Connection connection =DBConnection.getConnection();
			Statement statement=connection.createStatement();){
			
			
			ResultSet resultSet=statement.executeQuery(GET_ALL_ORDERS_QUERY);
			
			while(resultSet.next())
			{
				int ordersid=resultSet.getInt("ordersid");
				int userid=resultSet.getInt("userid");
				int restaurantid=resultSet.getInt("restaurantid");
				Timestamp orderDate=resultSet.getTimestamp("orderDate");
				double totalAmount=resultSet.getDouble("totalAmount");
				String status=resultSet.getString("status");
				String address=resultSet.getString("address");
				String paymentMode=resultSet.getString("paymentMode");
				
				Orders orders=new Orders(ordersid, userid, restaurantid, orderDate, totalAmount, address, status, paymentMode);
				
				ordersList.add(orders);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return ordersList;
	}

}
