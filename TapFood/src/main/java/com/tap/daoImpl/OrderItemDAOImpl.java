package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.OrderItemDAO;
import com.tap.model.OrderItem;
import com.tap.utility.DBConnection;

public class OrderItemDAOImpl implements OrderItemDAO {

	private static final String INSERT_ORDERITEM_QUERY = "INSERT into `orderitem` (`orderid`,`menuid`,`quantity`,`subtotal`) values(?,?,?,?)";
	private static final String GET_ORDERITEM_QUERY = "SELECT * FROM `orderitem` WHERE `orderitemid`=?";
	private static final String UPDATE_ORDERITEM_QUERY = "UPDATE `orderitem` SET `orderid`=?, `menuid`=?, `quantity`=?, `subtotal`=? WHERE `orderitemid`=?";
	private static final String DELETE_ORDERITEM_QUERY = "DELETE FROM `orderitem` WHERE `orderitemid`=?";
	private static final String GET_ALL_ORDERITEM_QUERY = "SELECT * FROM `orderitem`";

	@Override
	public void addOrderItem(OrderItem orderItem) {

		try (Connection connetion = DBConnection.getConnection();
				PreparedStatement prepareStatement = connetion.prepareStatement(INSERT_ORDERITEM_QUERY);) {

			prepareStatement.setInt(1, orderItem.getOrderId());
			prepareStatement.setInt(2, orderItem.getMenuId());
			prepareStatement.setInt(3, orderItem.getQuantity());
			prepareStatement.setDouble(4, orderItem.getSubTotal());

			int res = prepareStatement.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public OrderItem getOrderItem(int orderItemId) {

		OrderItem orderItem = null;
		try (Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(GET_ORDERITEM_QUERY);) {

			prepareStatement.setInt(1, orderItemId);

			ResultSet resultSet = prepareStatement.executeQuery();

			while (resultSet.next()) {
				int orderid = resultSet.getInt("orderid");
				int menuid = resultSet.getInt("menuid");
				int quantity = resultSet.getInt("quantity");
				double subtotal = resultSet.getDouble("subtotal");

				orderItem = new OrderItem(orderItemId, orderid, menuid, quantity, subtotal);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orderItem;
	}

	@Override
	public void updateOrderItem(OrderItem orderItem) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(UPDATE_ORDERITEM_QUERY);) {

			prepareStatement.setInt(1, orderItem.getOrderId());
			prepareStatement.setInt(2, orderItem.getMenuId());
			prepareStatement.setInt(3, orderItem.getQuantity());
			prepareStatement.setDouble(4, orderItem.getSubTotal());
			prepareStatement.setInt(5, orderItem.getOrderItemId());

			int res = prepareStatement.executeUpdate();

			System.out.println(res);

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public void deleteOrderItem(int orderItemId) {

		try (Connection connection = DBConnection.getConnection();
				PreparedStatement prepareStatement = connection.prepareStatement(DELETE_ORDERITEM_QUERY);) {

			prepareStatement.setInt(1, orderItemId);

			prepareStatement.executeUpdate();

		} catch (SQLException e) {
			e.printStackTrace();
		}

	}

	@Override
	public List<OrderItem> getAllOrderItems() {

		ArrayList<OrderItem> orderItemList = new ArrayList<OrderItem>();

		try (Connection connection = DBConnection.getConnection();
				Statement statement = connection.createStatement();) {

			ResultSet resultSet = statement.executeQuery(GET_ALL_ORDERITEM_QUERY);

			while (resultSet.next()) {
				int id = resultSet.getInt("orderitemid");
				int orderid = resultSet.getInt("orderid");
				int menuid = resultSet.getInt("menuid");
				int quantity = resultSet.getInt("quantity");
				double subtotal = resultSet.getDouble("subtotal");

				OrderItem orderItem = new OrderItem(id, orderid, menuid, quantity, subtotal);

				orderItemList.add(orderItem);
			}

		} catch (SQLException e) {
			e.printStackTrace();
		}

		return orderItemList;
	}

}
