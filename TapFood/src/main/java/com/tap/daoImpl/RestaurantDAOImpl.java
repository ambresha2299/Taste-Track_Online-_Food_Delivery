package com.tap.daoImpl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.tap.dao.RestaurantDAO;
import com.tap.model.Restaurant;
import com.tap.utility.DBConnection;

public class RestaurantDAOImpl implements RestaurantDAO {

	private static final String INSERT_Restaurant_QUERY="INSERT into `restaurant` (`name`,`address`,`phone`,`rating`,`cuisinetype`,`isactive`,`eta`,`adminuserid`,`imagepath`) values(?,?,?,?,?,?,?,?,?)";
	private static final String GET_Restaurant_QUERY="SELECT * FROM `restaurant` WHERE `restaurantid`=?";
	private static final String UPDATE_Restaurant_QUERY="UPDATE `restaurant` SET `name`=? ,`address`=?,  `phone`=?, `rating`=?, `cuisinetype`=?,`imagepath`=?";
	private static final String DELETE_Restaurant_QUERY="DELETE FROM `restaurant` WHERE `restaurantid`=?";
	private static final String GET_ALL_Restaurant_QUERY="SELECT * FROM `restaurant`";
	
	@Override
	public void addRestaurant(Restaurant restaurant) {
		
		try(Connection connetion=DBConnection.getConnection();
				PreparedStatement prepareStatement=connetion.prepareStatement(INSERT_Restaurant_QUERY);) {
				
				
				prepareStatement.setString(1, restaurant.getName());
				prepareStatement.setString(2, restaurant.getAddress());
				prepareStatement.setString(3, restaurant.getPhone());
				prepareStatement.setDouble(4, restaurant.getRating());
				prepareStatement.setString(5, restaurant.getCuisineType());
				prepareStatement.setBoolean(6, restaurant.isActive());
				prepareStatement.setInt(7, restaurant.getEta());
				prepareStatement.setInt(8, restaurant.getAdminUserId());
				prepareStatement.setString(9, restaurant.getImagePath());
			
				
				int res=prepareStatement.executeUpdate();
				
				
				
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
	}

	@Override
	public Restaurant getRestaurant(int restaurantId) {
		
		Restaurant restaurant=null;
		try(Connection connection =DBConnection.getConnection();
			PreparedStatement prepareStatement=connection.prepareStatement(GET_Restaurant_QUERY);) {
			
			
			prepareStatement.setInt(1, restaurantId);
			
			ResultSet resultSet=prepareStatement.executeQuery();
			
			
			while(resultSet.next())
			{
				int id=resultSet.getInt("restaurantId");
				String name=resultSet.getString("name");
				String address=resultSet.getString("address");
				String phone=resultSet.getString("phone");
				double rating=resultSet.getDouble("rating");
				String cuisinetype=resultSet.getString("cuisinetype");
				boolean isactive=resultSet.getBoolean("isactive");
				int eta=resultSet.getInt("eta");
				int adminuserid=resultSet.getInt("adminuserid");
				String imagepath=resultSet.getString("imagepath");
				
				restaurant=new Restaurant(restaurantId, name, address, phone, rating, cuisinetype, isactive, eta, id, imagepath);
			}
			

			
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		return restaurant;
	}

	@Override
	public void updateRestaurant(Restaurant restaurant) {
		
		try(Connection connection =DBConnection.getConnection();
				PreparedStatement prepareStatement=connection.prepareStatement(UPDATE_Restaurant_QUERY);) {
				
				prepareStatement.setString(1, restaurant.getName());
				prepareStatement.setString(2, restaurant.getAddress());
				prepareStatement.setString(3, restaurant.getPhone());
				prepareStatement.setDouble(4, restaurant.getRating());
				prepareStatement.setString(5, restaurant.getCuisineType());
				prepareStatement.setString(6, restaurant.getImagePath());
				
				int res=prepareStatement.executeUpdate();
				
				System.out.println(res);
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		
	}

	@Override
	public void deleteRestaurant(int restaurantId) {
		
		try(Connection connection =DBConnection.getConnection();
				PreparedStatement prepareStatement=connection.prepareStatement(DELETE_Restaurant_QUERY);	) {
				
				prepareStatement.setInt(1, restaurantId);
				
				prepareStatement.executeUpdate();
				
			} catch (SQLException e) {
				e.printStackTrace();
			}
		
	}

	@Override
	public List<Restaurant> getAllRestaurant() {
	
		
		ArrayList<Restaurant>restaurantList=new ArrayList<Restaurant>();
		
		try (Connection connection =DBConnection.getConnection();
			Statement statement=connection.createStatement();){
			
			
			ResultSet resultSet=statement.executeQuery(GET_ALL_Restaurant_QUERY);
			
			while(resultSet.next())
			{
				int id=resultSet.getInt("restaurantId");
				String name=resultSet.getString("name");
				String address=resultSet.getString("address");
				String phone=resultSet.getString("phone");
				double rating=resultSet.getDouble("rating");
				String cuisinetype=resultSet.getString("cuisinetype");
				boolean isactive=resultSet.getBoolean("isactive");
				int eta=resultSet.getInt("eta");
				int adminuserid=resultSet.getInt("adminuserid");
				String imagepath=resultSet.getString("imagepath");
				
				Restaurant restaurant=new Restaurant(id, name, address, phone, rating, cuisinetype, isactive, eta, adminuserid, imagepath);
				
				restaurantList.add(restaurant);
			}
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
		
		
		return restaurantList;
	}
	// ---------------- SEARCH RESTAURANTS ------------------
	public List<Restaurant> searchRestaurants(String keyword) {

	    List<Restaurant> list = new ArrayList<>();

	    String sql = "SELECT * FROM restaurant WHERE name LIKE ? OR cuisinetype LIKE ? OR address LIKE ?";

	    try (Connection connection = DBConnection.getConnection();
	         PreparedStatement ps = connection.prepareStatement(sql)) {

	        ps.setString(1, "%" + keyword + "%");
	        ps.setString(2, "%" + keyword + "%");
	        ps.setString(3, "%" + keyword + "%");

	        ResultSet rs = ps.executeQuery();

	        while (rs.next()) {

	            int id = rs.getInt("restaurantid");
	            String name = rs.getString("name");
	            String address = rs.getString("address");
	            String phone = rs.getString("phone");
	            double rating = rs.getDouble("rating");
	            String cuisine = rs.getString("cuisinetype");
	            boolean isActive = rs.getBoolean("isactive");
	            int eta = rs.getInt("eta");
	            int adminUserId = rs.getInt("adminuserid");
	            String imagepath = rs.getString("imagepath");

	            Restaurant r = new Restaurant(id, name, address, phone, rating, cuisine, isActive, eta, adminUserId, imagepath);
	            list.add(r);
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }

	    return list;
	}


}
